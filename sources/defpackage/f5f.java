package defpackage;
public final class f5f extends c78 {
    public final dv5 c;

    public f5f(String str, oh9 oh9Var) {
        super(str, null, false, 1);
        this.c = dv5.q(oh9Var);
    }

    @Override
    public final String getMessage() {
        String message = super.getMessage();
        dv5 dv5Var = this.c;
        if (dv5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + dv5Var;
    }
}
