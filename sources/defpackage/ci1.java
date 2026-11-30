package defpackage;

import android.view.View;
public final class ci1 implements View.OnClickListener {
    public final byte a;
    public final ii1 b;

    public ci1(ii1 ii1Var, byte b) {
        this.a = b;
        this.b = ii1Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        boolean z = true;
        ii1 ii1Var = this.b;
        switch (b) {
            case 0:
                ii1Var.g0(view);
                return;
            case 1:
                cq5 cq5Var = ii1Var.x;
                if (ii1Var.E == null) {
                    z = false;
                }
                cq5Var.n(z, new zh1(ii1Var, (byte) 2), new o1(ii1Var, (byte) 11), 0);
                ii1Var.L.H(0);
                ii1Var.L.K(43);
                ii1Var.n.d();
                return;
            case 2:
                if (!ii1Var.l0) {
                    ii1Var.k0();
                    return;
                } else if (ii1Var.c0) {
                    ii1Var.c0 = false;
                    ii1Var.m0();
                    return;
                } else {
                    return;
                }
            default:
                if (!ii1Var.c0) {
                    ii1Var.c0 = true;
                    ii1Var.m0();
                    return;
                }
                return;
        }
    }
}
