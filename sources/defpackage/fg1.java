package defpackage;
public final class fg1 implements Runnable {
    public final byte a;
    public final xg1 b;

    public fg1(xg1 xg1Var, byte b) {
        this.a = b;
        this.b = xg1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xg1 xg1Var = this.b;
        switch (b) {
            case 0:
                xg1Var.I0 = Integer.MAX_VALUE;
                xg1Var.i1();
                xg1Var.J0 = null;
                return;
            case 1:
                xg1Var.a1(false);
                xg1Var.F.f();
                return;
            default:
                xg1Var.Z0();
                return;
        }
    }
}
