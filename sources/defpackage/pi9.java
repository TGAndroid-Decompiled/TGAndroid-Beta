package defpackage;
public final class pi9 implements Runnable {
    public final byte a;
    public final gj9 b;

    public pi9(gj9 gj9Var, byte b) {
        this.a = b;
        this.b = gj9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gj9 gj9Var = this.b;
        switch (b) {
            case 0:
                gj9Var.F0();
                return;
            case 1:
                if (gj9Var.L0 != 0) {
                    gj9Var.b0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (gj9Var.L0 != 1) {
                    gj9Var.i0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                if (gj9Var.L0 != 2) {
                    gj9Var.w0.setVisibility(8);
                    return;
                }
                return;
            case 4:
                gj9Var.l0();
                return;
            case 5:
                gj9Var.u0(2147483646, 0, true);
                x77 x77Var = gj9Var.P0;
                if (x77Var != null) {
                    x77Var.f(false);
                    gj9Var.P0 = null;
                    return;
                }
                return;
            default:
                gj9Var.u0(0, 0, false);
                x77 x77Var2 = gj9Var.P0;
                if (x77Var2 != null) {
                    x77Var2.f(true);
                    gj9Var.P0 = null;
                    return;
                }
                return;
        }
    }
}
