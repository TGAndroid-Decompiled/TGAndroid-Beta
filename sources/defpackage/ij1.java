package defpackage;

import android.view.View;
public final class ij1 implements View.OnClickListener {
    public final byte a;
    public final pj1 b;

    public ij1(pj1 pj1Var, byte b) {
        this.a = b;
        this.b = pj1Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        pj1 pj1Var = this.b;
        switch (b) {
            case 0:
                pj1Var.g0(view);
                return;
            case 1:
                lt5 lt5Var = pj1Var.w;
                if (pj1Var.y != null) {
                    z = true;
                } else {
                    z = false;
                }
                lt5Var.n(z, new gj1(pj1Var, (byte) 1), new o1(pj1Var, (byte) 11), 0);
                pj1Var.K.I(0);
                pj1Var.K.L(43);
                pj1Var.h.d();
                return;
            case 2:
                if (!pj1Var.k0) {
                    pj1Var.l0();
                    return;
                } else if (pj1Var.b0) {
                    pj1Var.b0 = false;
                    pj1Var.n0();
                    return;
                } else {
                    return;
                }
            default:
                if (!pj1Var.b0) {
                    pj1Var.b0 = true;
                    pj1Var.n0();
                    return;
                }
                return;
        }
    }
}
