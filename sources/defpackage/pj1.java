package defpackage;

import android.view.View;
public final class pj1 implements View.OnClickListener {
    public final byte a;
    public final vj1 b;

    public pj1(vj1 vj1Var, byte b) {
        this.a = b;
        this.b = vj1Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        boolean z = true;
        vj1 vj1Var = this.b;
        switch (b) {
            case 0:
                vj1Var.n0(view);
                return;
            case 1:
                qu5 qu5Var = vj1Var.w;
                if (vj1Var.y == null) {
                    z = false;
                }
                qu5Var.n(z, new mj1(vj1Var, (byte) 0), new n1(vj1Var, (byte) 11), 0);
                vj1Var.N.I(0);
                vj1Var.N.L(43);
                vj1Var.h.d();
                return;
            case 2:
                if (!vj1Var.n0) {
                    vj1Var.s0();
                    return;
                } else if (vj1Var.e0) {
                    vj1Var.e0 = false;
                    vj1Var.u0();
                    return;
                } else {
                    return;
                }
            default:
                if (!vj1Var.e0) {
                    vj1Var.e0 = true;
                    vj1Var.u0();
                    return;
                }
                return;
        }
    }
}
