package defpackage;

import android.content.Context;
public final class k34 extends t7b {
    public final byte H3;
    public final l34 I3;

    public k34(l34 l34Var, Context context, int i, ysb ysbVar, int i2) {
        super(i, ysbVar, context);
        this.I3 = l34Var;
        this.H3 = i2;
    }

    @Override
    public final boolean H1() {
        return mb6.e(8200);
    }

    @Override
    public final void N1(int i) {
        boolean z;
        k14 k14Var;
        c24 c24Var;
        super.N1(i);
        l34 l34Var = this.I3;
        x34 x34Var = l34Var.H;
        k34 k34Var = l34Var.r;
        boolean z2 = true;
        if (k34Var.getSelectedCategory() == null) {
            z = true;
        } else {
            z = false;
        }
        int i2 = x34.U2;
        x34Var.M(z);
        byte b = this.H3;
        if (b == 1 && (c24Var = x34Var.J) != null) {
            if (k34Var.getSelectedCategory() != null) {
                z2 = false;
            }
            c24Var.n(z2);
        } else if (b == 0 && (k14Var = x34Var.C0) != null) {
            if (k34Var.getSelectedCategory() != null) {
                z2 = false;
            }
            k14Var.p0 = z2;
            k14Var.invalidate();
        }
        l34Var.g(false);
    }
}
