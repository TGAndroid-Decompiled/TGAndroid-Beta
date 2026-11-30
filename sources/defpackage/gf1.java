package defpackage;
public final class gf1 implements Runnable {
    public final byte a;
    public final yf1 b;

    public gf1(yf1 yf1Var, byte b) {
        this.a = b;
        this.b = yf1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yf1 yf1Var = this.b;
        switch (b) {
            case 0:
                yf1Var.I0 = Integer.MAX_VALUE;
                yf1Var.h1();
                yf1Var.J0 = null;
                return;
            case 1:
                yf1Var.Z0(false);
                yf1Var.F.f();
                return;
            default:
                yf1Var.Y0();
                return;
        }
    }
}
