package defpackage;
public final class lx9 implements Runnable {
    public final byte a;
    public final ey9 b;

    public lx9(ey9 ey9Var, byte b) {
        this.a = b;
        this.b = ey9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ey9 ey9Var = this.b;
        switch (b) {
            case 0:
                ey9Var.O0();
                return;
            case 1:
                if (ey9Var.O0 != 0) {
                    ey9Var.e0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (ey9Var.O0 != 1) {
                    ey9Var.l0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                if (ey9Var.O0 != 2) {
                    ey9Var.z0.setVisibility(8);
                    return;
                }
                return;
            case 4:
                ey9Var.v0();
                return;
            case 5:
                ey9Var.E0(2147483646, 0, true);
                vj7 vj7Var = ey9Var.S0;
                if (vj7Var != null) {
                    vj7Var.f(false);
                    ey9Var.S0 = null;
                    return;
                }
                return;
            default:
                ey9Var.E0(0, 0, false);
                vj7 vj7Var2 = ey9Var.S0;
                if (vj7Var2 != null) {
                    vj7Var2.f(true);
                    ey9Var.S0 = null;
                    return;
                }
                return;
        }
    }
}
