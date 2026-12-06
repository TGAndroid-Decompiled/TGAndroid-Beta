package defpackage;

import android.view.View;
public final class hj1 implements View.OnClickListener {
    public final byte a;
    public final nj1 b;

    public hj1(nj1 nj1Var, byte b) {
        this.a = b;
        this.b = nj1Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        boolean z = true;
        nj1 nj1Var = this.b;
        switch (b) {
            case 0:
                nj1Var.h0(view);
                return;
            case 1:
                is5 is5Var = nj1Var.x;
                if (nj1Var.E == null) {
                    z = false;
                }
                is5Var.n(z, new ej1(nj1Var, (byte) 2), new o1(nj1Var, (byte) 11), 0);
                nj1Var.L.I(0);
                nj1Var.L.L(43);
                nj1Var.n.d();
                return;
            case 2:
                if (!nj1Var.l0) {
                    nj1Var.l0();
                    return;
                } else if (nj1Var.c0) {
                    nj1Var.c0 = false;
                    nj1Var.n0();
                    return;
                } else {
                    return;
                }
            default:
                if (!nj1Var.c0) {
                    nj1Var.c0 = true;
                    nj1Var.n0();
                    return;
                }
                return;
        }
    }
}
