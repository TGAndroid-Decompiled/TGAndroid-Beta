package defpackage;
public final class vg1 implements Runnable {
    public final byte a;
    public final kh1 b;

    public vg1(kh1 kh1Var, byte b) {
        this.a = b;
        this.b = kh1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kh1 kh1Var = this.b;
        switch (b) {
            case 0:
                kh1Var.i1(false);
                kh1Var.I.f();
                return;
            case 1:
                kh1Var.L0 = Integer.MAX_VALUE;
                kh1Var.q1();
                kh1Var.M0 = null;
                return;
            default:
                kh1Var.h1();
                return;
        }
    }
}
