package defpackage;
public final class go9 implements Runnable {
    public final byte a;
    public final xo9 b;

    public go9(xo9 xo9Var, byte b) {
        this.a = b;
        this.b = xo9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xo9 xo9Var = this.b;
        switch (b) {
            case 0:
                xo9Var.O0();
                return;
            case 1:
                if (xo9Var.O0 != 0) {
                    xo9Var.e0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (xo9Var.O0 != 1) {
                    xo9Var.l0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                if (xo9Var.O0 != 2) {
                    xo9Var.z0.setVisibility(8);
                    return;
                }
                return;
            case 4:
                xo9Var.v0();
                return;
            case 5:
                xo9Var.E0(2147483646, 0, true);
                vc7 vc7Var = xo9Var.S0;
                if (vc7Var != null) {
                    vc7Var.f(false);
                    xo9Var.S0 = null;
                    return;
                }
                return;
            default:
                xo9Var.E0(0, 0, false);
                vc7 vc7Var2 = xo9Var.S0;
                if (vc7Var2 != null) {
                    vc7Var2.f(true);
                    xo9Var.S0 = null;
                    return;
                }
                return;
        }
    }
}
