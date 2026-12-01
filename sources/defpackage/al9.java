package defpackage;
public final class al9 implements Runnable {
    public final byte a;
    public final rl9 b;

    public al9(rl9 rl9Var, byte b) {
        this.a = b;
        this.b = rl9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rl9 rl9Var = this.b;
        switch (b) {
            case 0:
                rl9Var.G0();
                return;
            case 1:
                if (rl9Var.L0 != 0) {
                    rl9Var.b0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (rl9Var.L0 != 1) {
                    rl9Var.i0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                if (rl9Var.L0 != 2) {
                    rl9Var.w0.setVisibility(8);
                    return;
                }
                return;
            case 4:
                rl9Var.n0();
                return;
            case 5:
                rl9Var.w0(2147483646, 0, true);
                z97 z97Var = rl9Var.P0;
                if (z97Var != null) {
                    z97Var.f(false);
                    rl9Var.P0 = null;
                    return;
                }
                return;
            default:
                rl9Var.w0(0, 0, false);
                z97 z97Var2 = rl9Var.P0;
                if (z97Var2 != null) {
                    z97Var2.f(true);
                    rl9Var.P0 = null;
                    return;
                }
                return;
        }
    }
}
