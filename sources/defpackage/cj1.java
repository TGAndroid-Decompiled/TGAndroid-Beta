package defpackage;

import android.view.View;
public final class cj1 implements View.OnClickListener {
    public final byte a;
    public final ij1 b;

    public cj1(ij1 ij1Var, byte b) {
        this.a = b;
        this.b = ij1Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        boolean z = true;
        ij1 ij1Var = this.b;
        switch (b) {
            case 0:
                ij1Var.h0(view);
                return;
            case 1:
                ur5 ur5Var = ij1Var.x;
                if (ij1Var.E == null) {
                    z = false;
                }
                ur5Var.n(z, new zi1(ij1Var, (byte) 2), new o1(ij1Var, (byte) 11), 0);
                ij1Var.L.I(0);
                ij1Var.L.L(43);
                ij1Var.n.d();
                return;
            case 2:
                if (!ij1Var.l0) {
                    ij1Var.l0();
                    return;
                } else if (ij1Var.c0) {
                    ij1Var.c0 = false;
                    ij1Var.n0();
                    return;
                } else {
                    return;
                }
            default:
                if (!ij1Var.c0) {
                    ij1Var.c0 = true;
                    ij1Var.n0();
                    return;
                }
                return;
        }
    }
}
