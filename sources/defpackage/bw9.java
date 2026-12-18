package defpackage;
public final class bw9 implements Runnable {
    public final byte a;
    public final tw9 b;

    public bw9(tw9 tw9Var, byte b) {
        this.a = b;
        this.b = tw9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tw9 tw9Var = this.b;
        switch (b) {
            case 0:
                tw9Var.O0();
                return;
            case 1:
                if (tw9Var.O0 != 0) {
                    tw9Var.e0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (tw9Var.O0 != 1) {
                    tw9Var.l0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                if (tw9Var.O0 != 2) {
                    tw9Var.z0.setVisibility(8);
                    return;
                }
                return;
            case 4:
                tw9Var.u0();
                return;
            case 5:
                tw9Var.E0(2147483646, 0, true);
                ui7 ui7Var = tw9Var.S0;
                if (ui7Var != null) {
                    ui7Var.f(false);
                    tw9Var.S0 = null;
                    return;
                }
                return;
            default:
                tw9Var.E0(0, 0, false);
                ui7 ui7Var2 = tw9Var.S0;
                if (ui7Var2 != null) {
                    ui7Var2.f(true);
                    tw9Var.S0 = null;
                    return;
                }
                return;
        }
    }
}
