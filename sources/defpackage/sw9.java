package defpackage;
public final class sw9 implements Runnable {
    public final byte a;
    public final kx9 b;

    public sw9(kx9 kx9Var, byte b) {
        this.a = b;
        this.b = kx9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kx9 kx9Var = this.b;
        switch (b) {
            case 0:
                kx9Var.O0();
                return;
            case 1:
                if (kx9Var.O0 != 0) {
                    kx9Var.e0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (kx9Var.O0 != 1) {
                    kx9Var.l0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                if (kx9Var.O0 != 2) {
                    kx9Var.z0.setVisibility(8);
                    return;
                }
                return;
            case 4:
                kx9Var.v0();
                return;
            case 5:
                kx9Var.E0(2147483646, 0, true);
                qj7 qj7Var = kx9Var.S0;
                if (qj7Var != null) {
                    qj7Var.f(false);
                    kx9Var.S0 = null;
                    return;
                }
                return;
            default:
                kx9Var.E0(0, 0, false);
                qj7 qj7Var2 = kx9Var.S0;
                if (qj7Var2 != null) {
                    qj7Var2.f(true);
                    kx9Var.S0 = null;
                    return;
                }
                return;
        }
    }
}
