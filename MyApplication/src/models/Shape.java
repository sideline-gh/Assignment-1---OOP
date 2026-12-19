package models;

import java.util.ArrayList;

public class Shape {
    private ArrayList<Point> points = new ArrayList<>();


    public void addPoint(Point point){
        points.add(point);
    }

    public double calculatePerimeter(){
        if(points.size() < 2){
            return 0;
        }
        double perimeter = 0;
        for(int i = 0; i < points.size(); i++){
            Point current = points.get(i);
            Point next = points.get((i+1) % points.size());
            perimeter += current.distance(next);
        }
        return perimeter;
    }
    public double getAverageSide(){
        if(points.size() == 0){
            return Double.NaN;
        } else if (points.size() < 2){
            return 0;
        }
        return calculatePerimeter() / points.size();
    }
    public double getLongestSide(){
        if(points.size() < 2){
            return 0;
        }
        double longestSide = 0;
        for(int i = 0; i < points.size(); i++){
            Point currentPoint = points.get(i);
            Point nextPoint = points.get((i+1) % points.size());
            double side = currentPoint.distance(nextPoint);
            if(side > longestSide){
                longestSide = side;
            }
        }
        return longestSide;
    }
}
