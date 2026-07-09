import java.util.Scanner;
enum Operation {
    ADD,
    SUBTRACT,
    MULTIPLY,
    DIVIDE
}
public class CalculatorEnum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number");
        double a = sc.nextDouble();
        System.out.print("Enter second number");
        double b = sc.nextDouble();
        System.out.println("Choose Operation");
        System.out.println("1.ADD");
        System.out.println("2.SUBTRACT");
        System.out.println("3.MULTIPLY");
        System.out.println("4.DIVIDE");
        String choice=sc.next().toUpperCase();
        Operation op=Operation.valueOf(choice);
        switch (op) {
            case ADD:
                System.out.println("Result="+(a+b));
                break;
            case SUBTRACT:
                System.out.println("Result="+(a-b));
                break;
            case MULTIPLY:
                System.out.println("Result ="+(a*b));
                break;
            case DIVIDE:
                if (b!=0)
                    System.out.println("Result="+(a/b));
                else
                    System.out.println("Division by zero is not allowed");
                break;
        }
    }
}