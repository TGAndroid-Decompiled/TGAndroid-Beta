package defpackage;
public final class ohc extends o48 {
    public final rs5 c;

    public ohc(String str, yf9 yf9Var) {
        super(str, null, false, 1);
        this.c = rs5.q(yf9Var);
    }

    @Override
    public final String getMessage() {
        String message = super.getMessage();
        rs5 rs5Var = this.c;
        if (rs5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + rs5Var;
    }
}
