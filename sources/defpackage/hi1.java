package defpackage;
public final class hi1 implements Runnable {
    public final byte a;
    public final yi1 b;

    public hi1(yi1 yi1Var, byte b) {
        this.a = b;
        this.b = yi1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yi1 yi1Var = this.b;
        switch (b) {
            case 0:
                yi1Var.L0 = Integer.MAX_VALUE;
                yi1Var.q1();
                yi1Var.M0 = null;
                return;
            case 1:
                yi1Var.i1(false);
                yi1Var.I.f();
                return;
            default:
                yi1Var.h1();
                return;
        }
    }
}
