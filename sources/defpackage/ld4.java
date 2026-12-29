package defpackage;
public final class ld4 implements Runnable {
    public final byte a;
    public final yd4 b;

    public ld4(yd4 yd4Var, byte b) {
        this.a = b;
        this.b = yd4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yd4 yd4Var = this.b;
        switch (b) {
            case 0:
                yd4Var.C();
                return;
            default:
                yd4Var.requestLayout();
                return;
        }
    }
}
