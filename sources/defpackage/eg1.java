package defpackage;
public final class eg1 implements Runnable {
    public final byte a;
    public final wg1 b;

    public eg1(wg1 wg1Var, byte b) {
        this.a = b;
        this.b = wg1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wg1 wg1Var = this.b;
        switch (b) {
            case 0:
                wg1Var.I0 = Integer.MAX_VALUE;
                wg1Var.i1();
                wg1Var.J0 = null;
                return;
            case 1:
                wg1Var.a1(false);
                wg1Var.F.f();
                return;
            default:
                wg1Var.Z0();
                return;
        }
    }
}
