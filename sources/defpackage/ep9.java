package defpackage;
public final class ep9 implements Runnable {
    public final byte a;
    public final wp9 b;

    public ep9(wp9 wp9Var, byte b) {
        this.a = b;
        this.b = wp9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wp9 wp9Var = this.b;
        switch (b) {
            case 0:
                wp9Var.H0();
                return;
            case 1:
                if (wp9Var.L0 != 0) {
                    wp9Var.b0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (wp9Var.L0 != 1) {
                    wp9Var.i0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                if (wp9Var.L0 != 2) {
                    wp9Var.w0.setVisibility(8);
                    return;
                }
                return;
            case 4:
                wp9Var.o0();
                return;
            case 5:
                wp9Var.x0(2147483646, 0, true);
                ed7 ed7Var = wp9Var.P0;
                if (ed7Var != null) {
                    ed7Var.f(false);
                    wp9Var.P0 = null;
                    return;
                }
                return;
            default:
                wp9Var.x0(0, 0, false);
                ed7 ed7Var2 = wp9Var.P0;
                if (ed7Var2 != null) {
                    ed7Var2.f(true);
                    wp9Var.P0 = null;
                    return;
                }
                return;
        }
    }
}
