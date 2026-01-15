public class HelloJava {

       public static void main(String[] args) {

        System.out.println("Hello, Java World!");
        System.out.println("Command-line arguments:");
        for (int i = 0; i < args.length; i++) {
            System.out.println("Argument " + i + ": " + args[i]);
        }
    }
}