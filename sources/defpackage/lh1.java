package defpackage;
public final class lh1 implements Runnable {
    public final byte a;
    public final ci1 b;

    public lh1(ci1 ci1Var, byte b) {
        this.a = b;
        this.b = ci1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ci1 ci1Var = this.b;
        switch (b) {
            case 0:
                ci1Var.L0 = Integer.MAX_VALUE;
                ci1Var.q1();
                ci1Var.M0 = null;
                return;
            case 1:
                ci1Var.i1(false);
                ci1Var.I.f();
                return;
            default:
                ci1Var.h1();
                return;
        }
    }
}
