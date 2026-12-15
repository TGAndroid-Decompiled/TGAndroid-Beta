package defpackage;

import android.view.View;
public final class lj1 implements View.OnClickListener {
    public final byte a;
    public final sj1 b;

    public lj1(sj1 sj1Var, byte b) {
        this.a = b;
        this.b = sj1Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        sj1 sj1Var = this.b;
        switch (b) {
            case 0:
                sj1Var.g0(view);
                return;
            case 1:
                iu5 iu5Var = sj1Var.w;
                if (sj1Var.y != null) {
                    z = true;
                } else {
                    z = false;
                }
                iu5Var.n(z, new jj1(sj1Var, (byte) 1), new o1(sj1Var, (byte) 11), 0);
                sj1Var.K.I(0);
                sj1Var.K.L(43);
                sj1Var.h.d();
                return;
            case 2:
                if (!sj1Var.k0) {
                    sj1Var.l0();
                    return;
                } else if (sj1Var.b0) {
                    sj1Var.b0 = false;
                    sj1Var.n0();
                    return;
                } else {
                    return;
                }
            default:
                if (!sj1Var.b0) {
                    sj1Var.b0 = true;
                    sj1Var.n0();
                    return;
                }
                return;
        }
    }
}
