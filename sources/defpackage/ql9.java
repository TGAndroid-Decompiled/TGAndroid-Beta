package defpackage;
public final class ql9 implements Runnable {
    public final byte a;
    public final hm9 b;

    public ql9(hm9 hm9Var, byte b) {
        this.a = b;
        this.b = hm9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hm9 hm9Var = this.b;
        switch (b) {
            case 0:
                hm9Var.G0();
                return;
            case 1:
                if (hm9Var.L0 != 0) {
                    hm9Var.b0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (hm9Var.L0 != 1) {
                    hm9Var.i0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                if (hm9Var.L0 != 2) {
                    hm9Var.w0.setVisibility(8);
                    return;
                }
                return;
            case 4:
                hm9Var.n0();
                return;
            case 5:
                hm9Var.w0(2147483646, 0, true);
                ta7 ta7Var = hm9Var.P0;
                if (ta7Var != null) {
                    ta7Var.f(false);
                    hm9Var.P0 = null;
                    return;
                }
                return;
            default:
                hm9Var.w0(0, 0, false);
                ta7 ta7Var2 = hm9Var.P0;
                if (ta7Var2 != null) {
                    ta7Var2.f(true);
                    hm9Var.P0 = null;
                    return;
                }
                return;
        }
    }
}
