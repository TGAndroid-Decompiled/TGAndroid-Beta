package defpackage;

import android.view.View;
public final class oi1 implements View.OnClickListener {
    public final byte a;
    public final ui1 b;

    public oi1(ui1 ui1Var, byte b) {
        this.a = b;
        this.b = ui1Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        boolean z = true;
        ui1 ui1Var = this.b;
        switch (b) {
            case 0:
                ui1Var.g0(view);
                return;
            case 1:
                zq5 zq5Var = ui1Var.x;
                if (ui1Var.E == null) {
                    z = false;
                }
                zq5Var.n(z, new li1(ui1Var, (byte) 2), new o1(ui1Var, (byte) 11), 0);
                ui1Var.L.H(0);
                ui1Var.L.K(43);
                ui1Var.n.d();
                return;
            case 2:
                if (!ui1Var.l0) {
                    ui1Var.k0();
                    return;
                } else if (ui1Var.c0) {
                    ui1Var.c0 = false;
                    ui1Var.m0();
                    return;
                } else {
                    return;
                }
            default:
                if (!ui1Var.c0) {
                    ui1Var.c0 = true;
                    ui1Var.m0();
                    return;
                }
                return;
        }
    }
}
