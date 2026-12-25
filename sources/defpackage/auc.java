package defpackage;
public final class auc extends be8 {
    public final x06 c;

    public auc(String str, zp9 zp9Var) {
        super(str, null, false, 1);
        this.c = x06.q(zp9Var);
    }

    @Override
    public final String getMessage() {
        String message = super.getMessage();
        x06 x06Var = this.c;
        if (x06Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + x06Var;
    }
}
