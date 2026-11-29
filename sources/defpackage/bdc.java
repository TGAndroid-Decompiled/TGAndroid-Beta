package defpackage;
public final class bdc extends q08 {
    public final kq5 c;

    public bdc(String str, bc9 bc9Var) {
        super(str, null, false, 1);
        this.c = kq5.q(bc9Var);
    }

    @Override
    public final String getMessage() {
        String message = super.getMessage();
        kq5 kq5Var = this.c;
        if (kq5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + kq5Var;
    }
}
