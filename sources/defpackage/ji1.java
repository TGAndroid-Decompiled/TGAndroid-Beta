package defpackage;
public final class ji1 implements Runnable {
    public final byte a;
    public final aj1 b;

    public ji1(aj1 aj1Var, byte b) {
        this.a = b;
        this.b = aj1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        aj1 aj1Var = this.b;
        switch (b) {
            case 0:
                aj1Var.L0 = Integer.MAX_VALUE;
                aj1Var.q1();
                aj1Var.M0 = null;
                return;
            case 1:
                aj1Var.i1(false);
                aj1Var.I.f();
                return;
            default:
                aj1Var.h1();
                return;
        }
    }
}
