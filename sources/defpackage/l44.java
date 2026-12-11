package defpackage;

import android.content.Context;
public final class l44 extends abb {
    public final byte I3;
    public final m44 J3;

    public l44(m44 m44Var, Context context, int i, ewb ewbVar, int i2) {
        super(i, ewbVar, context);
        this.J3 = m44Var;
        this.I3 = i2;
    }

    @Override
    public final boolean I1() {
        return ae6.e(8200);
    }

    @Override
    public final void O1(int i) {
        boolean z;
        l24 l24Var;
        d34 d34Var;
        super.O1(i);
        m44 m44Var = this.J3;
        y44 y44Var = m44Var.H;
        l44 l44Var = m44Var.r;
        boolean z2 = true;
        if (l44Var.getSelectedCategory() == null) {
            z = true;
        } else {
            z = false;
        }
        int i2 = y44.U2;
        y44Var.M(z);
        byte b = this.I3;
        if (b == 1 && (d34Var = y44Var.J) != null) {
            if (l44Var.getSelectedCategory() != null) {
                z2 = false;
            }
            d34Var.n(z2);
        } else if (b == 0 && (l24Var = y44Var.C0) != null) {
            if (l44Var.getSelectedCategory() != null) {
                z2 = false;
            }
            l24Var.p0 = z2;
            l24Var.invalidate();
        }
        m44Var.g(false);
    }
}
