package defpackage;

import android.content.Context;
public final class j44 extends jab {
    public final byte I3;
    public final k44 J3;

    public j44(k44 k44Var, Context context, int i, nvb nvbVar, int i2) {
        super(i, nvbVar, context);
        this.J3 = k44Var;
        this.I3 = i2;
    }

    @Override
    public final boolean I1() {
        return wc6.e(8200);
    }

    @Override
    public final void O1(int i) {
        boolean z;
        j24 j24Var;
        b34 b34Var;
        super.O1(i);
        k44 k44Var = this.J3;
        w44 w44Var = k44Var.H;
        j44 j44Var = k44Var.r;
        boolean z2 = true;
        if (j44Var.getSelectedCategory() == null) {
            z = true;
        } else {
            z = false;
        }
        int i2 = w44.U2;
        w44Var.M(z);
        byte b = this.I3;
        if (b == 1 && (b34Var = w44Var.J) != null) {
            if (j44Var.getSelectedCategory() != null) {
                z2 = false;
            }
            b34Var.n(z2);
        } else if (b == 0 && (j24Var = w44Var.C0) != null) {
            if (j44Var.getSelectedCategory() != null) {
                z2 = false;
            }
            j24Var.p0 = z2;
            j24Var.invalidate();
        }
        k44Var.g(false);
    }
}
