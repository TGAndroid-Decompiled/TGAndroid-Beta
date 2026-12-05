package defpackage;
public final class vm7 implements Runnable {
    public final byte a;
    public final cn7 b;

    public vm7(cn7 cn7Var, byte b) {
        this.a = b;
        this.b = cn7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cn7 cn7Var = this.b;
        switch (b) {
            case 0:
                cn7Var.dismiss();
                return;
            case 1:
                cn7Var.W0(true, false);
                return;
            default:
                cn7Var.W0(true, false);
                return;
        }
    }
}
