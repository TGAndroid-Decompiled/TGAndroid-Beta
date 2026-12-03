package defpackage;
public final class pl9 implements Runnable {
    public final byte a;
    public final gm9 b;

    public pl9(gm9 gm9Var, byte b) {
        this.a = b;
        this.b = gm9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gm9 gm9Var = this.b;
        switch (b) {
            case 0:
                gm9Var.G0();
                return;
            case 1:
                if (gm9Var.L0 != 0) {
                    gm9Var.b0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (gm9Var.L0 != 1) {
                    gm9Var.i0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                if (gm9Var.L0 != 2) {
                    gm9Var.w0.setVisibility(8);
                    return;
                }
                return;
            case 4:
                gm9Var.n0();
                return;
            case 5:
                gm9Var.w0(2147483646, 0, true);
                sa7 sa7Var = gm9Var.P0;
                if (sa7Var != null) {
                    sa7Var.f(false);
                    gm9Var.P0 = null;
                    return;
                }
                return;
            default:
                gm9Var.w0(0, 0, false);
                sa7 sa7Var2 = gm9Var.P0;
                if (sa7Var2 != null) {
                    sa7Var2.f(true);
                    gm9Var.P0 = null;
                    return;
                }
                return;
        }
    }
}
