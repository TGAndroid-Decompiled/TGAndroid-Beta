package defpackage;
public final class btc extends md8 {
    public final uz5 c;

    public btc(String str, hp9 hp9Var) {
        super(str, null, false, 1);
        this.c = uz5.q(hp9Var);
    }

    @Override
    public final String getMessage() {
        String message = super.getMessage();
        uz5 uz5Var = this.c;
        if (uz5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + uz5Var;
    }
}
