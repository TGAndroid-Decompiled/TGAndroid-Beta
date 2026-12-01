package defpackage;

import android.content.Context;
public final class j34 extends u7b {
    public final byte H3;
    public final k34 I3;

    public j34(k34 k34Var, Context context, int i, atb atbVar, int i2) {
        super(i, atbVar, context);
        this.I3 = k34Var;
        this.H3 = i2;
    }

    @Override
    public final boolean H1() {
        return mb6.e(8200);
    }

    @Override
    public final void N1(int i) {
        boolean z;
        j14 j14Var;
        b24 b24Var;
        super.N1(i);
        k34 k34Var = this.I3;
        w34 w34Var = k34Var.H;
        j34 j34Var = k34Var.r;
        boolean z2 = true;
        if (j34Var.getSelectedCategory() == null) {
            z = true;
        } else {
            z = false;
        }
        int i2 = w34.U2;
        w34Var.M(z);
        byte b = this.H3;
        if (b == 1 && (b24Var = w34Var.J) != null) {
            if (j34Var.getSelectedCategory() != null) {
                z2 = false;
            }
            b24Var.n(z2);
        } else if (b == 0 && (j14Var = w34Var.C0) != null) {
            if (j34Var.getSelectedCategory() != null) {
                z2 = false;
            }
            j14Var.p0 = z2;
            j14Var.invalidate();
        }
        k34Var.g(false);
    }
}
