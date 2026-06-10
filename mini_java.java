import java.util.*;

class Person {
    String name;
    int age;
    void getDetails() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name: ");
        name = sc.nextLine();
        System.out.print("Enter age: ");
        age = sc.nextInt();
    }
}

class Student extends Person {
    int rollno;
    int m1,m2,m3;
    double average;
    double percentage;

    void getStudentDetails() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter roll number: ");
        rollno = sc.nextInt();
        System.out.print("Enter marks for subject 1: ");
        m1 = sc.nextInt();
        System.out.print("Enter marks for subject 2: ");
        m2 = sc.nextInt();
        System.out.print("Enter marks for subject 3: ");
        m3 = sc.nextInt();
    }
    double calculateAverage() {
        average = (m1 + m2 + m3) / 3.0;
        return average;
    }
    double calculatePercentage() {
        percentage = (m1 + m2 + m3) / 300.0 * 100;
        return percentage;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Roll Number: " + rollno);
        System.out.println("Marks for Subject 1: " + m1);
        System.out.println("Marks for Subject 2: " + m2);
        System.out.println("Marks for Subject 3: " + m3);
        System.out.println("Average: " + calculateAverage());
        System.out.println("Percentage: " + calculatePercentage());
    }
}

public class mini_java {
    public static void main(String[] args) {
        /*Scanner sc = new Scanner(System.in);
        /*Student s1 = new Student();
        s1.getDetails(sc);
        s1.getStudentDetails(sc);
        s1.calculateAverage();
        s1.calculatePercentage();
        s1.display();*/

        //for multiple students
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        Student[] students = new Student[n]; //creating an array of Student objects
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Student " + (i + 1));
            students[i] = new Student();//creating a object for each student
            students[i].getDetails();
            students[i].getStudentDetails();
        }
        System.out.println("\n STUDENT REPORT");
        for (int i = 0; i < n; i++) {
            students[i].display();
        }
        sc.close();
    }
}