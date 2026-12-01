package defpackage;
public final class efc extends q28 {
    public final or5 c;

    public efc(String str, de9 de9Var) {
        super(str, null, false, 1);
        this.c = or5.q(de9Var);
    }

    @Override
    public final String getMessage() {
        String message = super.getMessage();
        or5 or5Var = this.c;
        if (or5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + or5Var;
    }
}
