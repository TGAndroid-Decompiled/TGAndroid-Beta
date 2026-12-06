package defpackage;
public final class lg1 implements Runnable {
    public final byte a;
    public final dh1 b;

    public lg1(dh1 dh1Var, byte b) {
        this.a = b;
        this.b = dh1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dh1 dh1Var = this.b;
        switch (b) {
            case 0:
                dh1Var.I0 = Integer.MAX_VALUE;
                dh1Var.i1();
                dh1Var.J0 = null;
                return;
            case 1:
                dh1Var.a1(false);
                dh1Var.F.f();
                return;
            default:
                dh1Var.Z0();
                return;
        }
    }
}
