package defpackage;
public final class fic extends r58 {
    public final bu5 c;

    public fic(String str, dh9 dh9Var) {
        super(str, null, false, 1);
        this.c = bu5.q(dh9Var);
    }

    @Override
    public final String getMessage() {
        String message = super.getMessage();
        bu5 bu5Var = this.c;
        if (bu5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + bu5Var;
    }
}
