import java.util.Scanner;

public class StudentTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        int[] grades = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter grade for Student " + (i + 1) + ": ");
            grades[i] = sc.nextInt();
        }

        int sum;
        int highest;
        int lowest;
        double average;

        sum = 0;
        highest = grades[0];
        lowest = grades[0];

        for (int i = 0; i < n; i++) {

            sum = sum + grades[i];

            if (grades[i] > highest) {
                highest = grades[i];
            }

            if (grades[i] < lowest) {
                lowest = grades[i];
            }
        }

        average = (double) sum / n;

        System.out.println("\n----- Student Grade Report -----");
        System.out.println("Average Score : " + average);
        System.out.println("Highest Score : " + highest);
        System.out.println("Lowest Score  : " + lowest);

        sc.close();
    }
}