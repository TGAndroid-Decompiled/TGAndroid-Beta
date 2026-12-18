package defpackage;

import android.view.View;
public final class fk1 implements View.OnClickListener {
    public final byte a;
    public final mk1 b;

    public fk1(mk1 mk1Var, byte b) {
        this.a = b;
        this.b = mk1Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        mk1 mk1Var = this.b;
        switch (b) {
            case 0:
                mk1Var.m0(view);
                return;
            case 1:
                fz5 fz5Var = mk1Var.w;
                if (mk1Var.y != null) {
                    z = true;
                } else {
                    z = false;
                }
                fz5Var.n(z, new dk1(mk1Var, (byte) 1), new n1(mk1Var, (byte) 11), 0);
                mk1Var.N.I(0);
                mk1Var.N.L(43);
                mk1Var.h.d();
                return;
            case 2:
                if (!mk1Var.n0) {
                    mk1Var.r0();
                    return;
                } else if (mk1Var.e0) {
                    mk1Var.e0 = false;
                    mk1Var.t0();
                    return;
                } else {
                    return;
                }
            default:
                if (!mk1Var.e0) {
                    mk1Var.e0 = true;
                    mk1Var.t0();
                    return;
                }
                return;
        }
    }
}
