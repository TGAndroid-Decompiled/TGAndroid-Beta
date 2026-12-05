package defpackage;
public final class oo8 implements Runnable {
    public final byte a;
    public final xo8 b;

    public oo8(xo8 xo8Var, boolean z) {
        this.a = (byte) 0;
        this.b = xo8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xo8 xo8Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new oo8(xo8Var, (byte) 3));
                ld2 ld2Var = xo8Var.M;
                if (ld2Var != null) {
                    ld2Var.setVisibility(0);
                    ld2 ld2Var2 = xo8Var.M;
                    ld2Var2.g6 = null;
                    ld2Var2.invalidate();
                }
                uu1 uu1Var = xo8Var.f0;
                if (uu1Var != null) {
                    pl.e3(uu1Var);
                    xo8Var.f0 = null;
                    return;
                }
                return;
            case 1:
                xo8Var.b(false);
                return;
            case 2:
                xo8Var.b(false);
                return;
            default:
                xo8Var.c();
                return;
        }
    }

    public oo8(xo8 xo8Var, byte b) {
        this.a = b;
        this.b = xo8Var;
    }
}
