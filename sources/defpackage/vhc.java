package defpackage;
public final class vhc extends u48 {
    public final ys5 c;

    public vhc(String str, ig9 ig9Var) {
        super(str, null, false, 1);
        this.c = ys5.q(ig9Var);
    }

    @Override
    public final String getMessage() {
        String message = super.getMessage();
        ys5 ys5Var = this.c;
        if (ys5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + ys5Var;
    }
}
