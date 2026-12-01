package defpackage;
public final class li1 implements Runnable {
    public final byte a;
    public final ui1 b;

    public li1(ui1 ui1Var, byte b) {
        this.a = b;
        this.b = ui1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ui1 ui1Var = this.b;
        switch (b) {
            case 0:
                ui1Var.l0(true);
                return;
            case 1:
                ui1Var.l0 = true;
                ui1Var.m0();
                return;
            case 2:
                ui1Var.E = null;
                ui1Var.F = null;
                ui1Var.n0 = null;
                ui1Var.o0 = null;
                ui1Var.q0 = null;
                ui1Var.p0 = null;
                ui1Var.r0 = 0.0d;
                ui1Var.i0(false, true);
                ui1Var.f.n(null, null, ui1Var.w, null);
                ui1Var.n.setAnimation(ui1Var.L);
                ui1Var.L.H(0);
                return;
            default:
                ui1Var.l0 = true;
                if (ui1Var.y.length() > 0) {
                    ui1Var.d0(ui1Var.y.getText().toString());
                }
                ui1Var.m0();
                return;
        }
    }
}
