package defpackage;
public final class bp9 implements Runnable {
    public final byte a;
    public final tp9 b;

    public bp9(tp9 tp9Var, byte b) {
        this.a = b;
        this.b = tp9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tp9 tp9Var = this.b;
        switch (b) {
            case 0:
                tp9Var.H0();
                return;
            case 1:
                if (tp9Var.L0 != 0) {
                    tp9Var.b0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (tp9Var.L0 != 1) {
                    tp9Var.i0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                if (tp9Var.L0 != 2) {
                    tp9Var.w0.setVisibility(8);
                    return;
                }
                return;
            case 4:
                tp9Var.o0();
                return;
            case 5:
                tp9Var.x0(2147483646, 0, true);
                bd7 bd7Var = tp9Var.P0;
                if (bd7Var != null) {
                    bd7Var.f(false);
                    tp9Var.P0 = null;
                    return;
                }
                return;
            default:
                tp9Var.x0(0, 0, false);
                bd7 bd7Var2 = tp9Var.P0;
                if (bd7Var2 != null) {
                    bd7Var2.f(true);
                    tp9Var.P0 = null;
                    return;
                }
                return;
        }
    }
}
