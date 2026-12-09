package defpackage;
public final class pg1 implements Runnable {
    public final byte a;
    public final hh1 b;

    public pg1(hh1 hh1Var, byte b) {
        this.a = b;
        this.b = hh1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hh1 hh1Var = this.b;
        switch (b) {
            case 0:
                hh1Var.I0 = Integer.MAX_VALUE;
                hh1Var.i1();
                hh1Var.J0 = null;
                return;
            case 1:
                hh1Var.a1(false);
                hh1Var.F.f();
                return;
            default:
                hh1Var.Z0();
                return;
        }
    }
}
