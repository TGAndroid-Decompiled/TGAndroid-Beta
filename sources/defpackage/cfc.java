package defpackage;
public final class cfc extends p28 {
    public final pr5 c;

    public cfc(String str, ce9 ce9Var) {
        super(str, null, false, 1);
        this.c = pr5.q(ce9Var);
    }

    @Override
    public final String getMessage() {
        String message = super.getMessage();
        pr5 pr5Var = this.c;
        if (pr5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + pr5Var;
    }
}
