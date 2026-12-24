package defpackage;
public final class sx9 implements Runnable {
    public final byte a;
    public final ly9 b;

    public sx9(ly9 ly9Var, byte b) {
        this.a = b;
        this.b = ly9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ly9 ly9Var = this.b;
        switch (b) {
            case 0:
                ly9Var.O0();
                return;
            case 1:
                if (ly9Var.O0 != 0) {
                    ly9Var.e0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (ly9Var.O0 != 1) {
                    ly9Var.l0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                if (ly9Var.O0 != 2) {
                    ly9Var.z0.setVisibility(8);
                    return;
                }
                return;
            case 4:
                ly9Var.u0();
                return;
            case 5:
                ly9Var.E0(2147483646, 0, true);
                fk7 fk7Var = ly9Var.S0;
                if (fk7Var != null) {
                    fk7Var.f(false);
                    ly9Var.S0 = null;
                    return;
                }
                return;
            default:
                ly9Var.E0(0, 0, false);
                fk7 fk7Var2 = ly9Var.S0;
                if (fk7Var2 != null) {
                    fk7Var2.f(true);
                    ly9Var.S0 = null;
                    return;
                }
                return;
        }
    }
}
