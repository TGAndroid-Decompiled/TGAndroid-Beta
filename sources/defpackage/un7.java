package defpackage;
public final class un7 implements Runnable {
    public final byte a;
    public final co7 b;

    public un7(co7 co7Var, byte b) {
        this.a = b;
        this.b = co7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        co7 co7Var = this.b;
        switch (b) {
            case 0:
                co7Var.dismiss();
                return;
            case 1:
                co7Var.W0(true, false);
                return;
            default:
                co7Var.W0(true, false);
                return;
        }
    }
}
