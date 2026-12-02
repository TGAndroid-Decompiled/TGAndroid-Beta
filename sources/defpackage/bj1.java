package defpackage;

import android.view.View;
public final class bj1 implements View.OnClickListener {
    public final byte a;
    public final hj1 b;

    public bj1(hj1 hj1Var, byte b) {
        this.a = b;
        this.b = hj1Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        boolean z = true;
        hj1 hj1Var = this.b;
        switch (b) {
            case 0:
                hj1Var.h0(view);
                return;
            case 1:
                tr5 tr5Var = hj1Var.x;
                if (hj1Var.E == null) {
                    z = false;
                }
                tr5Var.n(z, new yi1(hj1Var, (byte) 2), new o1(hj1Var, (byte) 11), 0);
                hj1Var.L.H(0);
                hj1Var.L.K(43);
                hj1Var.n.d();
                return;
            case 2:
                if (!hj1Var.l0) {
                    hj1Var.l0();
                    return;
                } else if (hj1Var.c0) {
                    hj1Var.c0 = false;
                    hj1Var.n0();
                    return;
                } else {
                    return;
                }
            default:
                if (!hj1Var.c0) {
                    hj1Var.c0 = true;
                    hj1Var.n0();
                    return;
                }
                return;
        }
    }
}
