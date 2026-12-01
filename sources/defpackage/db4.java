package defpackage;
public final class db4 implements Runnable {
    public final byte a;
    public final nb4 b;

    public db4(nb4 nb4Var, byte b) {
        this.a = b;
        this.b = nb4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nb4 nb4Var = this.b;
        switch (b) {
            case 0:
                nb4Var.s();
                return;
            default:
                nb4Var.requestLayout();
                return;
        }
    }
}
