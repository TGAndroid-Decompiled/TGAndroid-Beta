package defpackage;

import android.view.View;
public final class lj1 implements View.OnClickListener {
    public final byte a;
    public final rj1 b;

    public lj1(rj1 rj1Var, byte b) {
        this.a = b;
        this.b = rj1Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        boolean z = true;
        rj1 rj1Var = this.b;
        switch (b) {
            case 0:
                rj1Var.h0(view);
                return;
            case 1:
                mt5 mt5Var = rj1Var.x;
                if (rj1Var.E == null) {
                    z = false;
                }
                mt5Var.n(z, new ij1(rj1Var, (byte) 2), new o1(rj1Var, (byte) 11), 0);
                rj1Var.L.I(0);
                rj1Var.L.L(43);
                rj1Var.n.d();
                return;
            case 2:
                if (!rj1Var.l0) {
                    rj1Var.l0();
                    return;
                } else if (rj1Var.c0) {
                    rj1Var.c0 = false;
                    rj1Var.n0();
                    return;
                } else {
                    return;
                }
            default:
                if (!rj1Var.c0) {
                    rj1Var.c0 = true;
                    rj1Var.n0();
                    return;
                }
                return;
        }
    }
}
