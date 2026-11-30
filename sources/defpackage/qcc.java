package defpackage;
public final class qcc extends e08 {
    public final op5 c;

    public qcc(String str, rb9 rb9Var) {
        super(str, null, false, 1);
        this.c = op5.q(rb9Var);
    }

    @Override
    public final String getMessage() {
        String message = super.getMessage();
        op5 op5Var = this.c;
        if (op5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + op5Var;
    }
}
