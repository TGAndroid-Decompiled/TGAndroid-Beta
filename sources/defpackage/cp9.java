package defpackage;
public final class cp9 implements Runnable {
    public final byte a;
    public final up9 b;

    public cp9(up9 up9Var, byte b) {
        this.a = b;
        this.b = up9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        up9 up9Var = this.b;
        switch (b) {
            case 0:
                up9Var.H0();
                return;
            case 1:
                if (up9Var.L0 != 0) {
                    up9Var.b0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (up9Var.L0 != 1) {
                    up9Var.i0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                if (up9Var.L0 != 2) {
                    up9Var.w0.setVisibility(8);
                    return;
                }
                return;
            case 4:
                up9Var.o0();
                return;
            case 5:
                up9Var.x0(2147483646, 0, true);
                cd7 cd7Var = up9Var.P0;
                if (cd7Var != null) {
                    cd7Var.f(false);
                    up9Var.P0 = null;
                    return;
                }
                return;
            default:
                up9Var.x0(0, 0, false);
                cd7 cd7Var2 = up9Var.P0;
                if (cd7Var2 != null) {
                    cd7Var2.f(true);
                    up9Var.P0 = null;
                    return;
                }
                return;
        }
    }
}
