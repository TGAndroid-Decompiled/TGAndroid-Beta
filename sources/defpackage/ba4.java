package defpackage;
public final class ba4 implements Runnable {
    public final byte a;
    public final la4 b;

    public ba4(la4 la4Var, byte b) {
        this.a = b;
        this.b = la4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        la4 la4Var = this.b;
        switch (b) {
            case 0:
                la4Var.t();
                return;
            default:
                la4Var.requestLayout();
                return;
        }
    }
}
