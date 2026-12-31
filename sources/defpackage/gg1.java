package defpackage;
public final class gg1 implements Runnable {
    public final byte a;
    public final vg1 b;

    public gg1(vg1 vg1Var, byte b) {
        this.a = b;
        this.b = vg1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vg1 vg1Var = this.b;
        switch (b) {
            case 0:
                vg1Var.i1(false);
                vg1Var.I.f();
                return;
            case 1:
                vg1Var.L0 = Integer.MAX_VALUE;
                vg1Var.q1();
                vg1Var.M0 = null;
                return;
            default:
                vg1Var.h1();
                return;
        }
    }
}
