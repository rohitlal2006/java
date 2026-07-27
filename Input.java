import java.util.Scanner;

public class Input {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("please enter some input: ");
        int rollno = input.nextInt();

        System.out.println("your roll number is " + rollno);

        System.out.println("enter your name:");
        String name = input.next();

        System.out.println("your name" + name);

        input.close();
    }
}