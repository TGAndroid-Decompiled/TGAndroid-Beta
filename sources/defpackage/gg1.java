package defpackage;
public final class gg1 implements Runnable {
    public final byte a;
    public final yg1 b;

    public gg1(yg1 yg1Var, byte b) {
        this.a = b;
        this.b = yg1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yg1 yg1Var = this.b;
        switch (b) {
            case 0:
                yg1Var.I0 = Integer.MAX_VALUE;
                yg1Var.i1();
                yg1Var.J0 = null;
                return;
            case 1:
                yg1Var.a1(false);
                yg1Var.F.f();
                return;
            default:
                yg1Var.Z0();
                return;
        }
    }
}
