package defpackage;

import android.content.Context;
public final class e44 extends m8b {
    public final byte H3;
    public final f44 I3;

    public e44(f44 f44Var, Context context, int i, rtb rtbVar, int i2) {
        super(i, rtbVar, context);
        this.I3 = f44Var;
        this.H3 = i2;
    }

    @Override
    public final boolean I1() {
        return fc6.e(8200);
    }

    @Override
    public final void O1(int i) {
        boolean z;
        e24 e24Var;
        w24 w24Var;
        super.O1(i);
        f44 f44Var = this.I3;
        r44 r44Var = f44Var.H;
        e44 e44Var = f44Var.r;
        boolean z2 = true;
        if (e44Var.getSelectedCategory() == null) {
            z = true;
        } else {
            z = false;
        }
        int i2 = r44.U2;
        r44Var.M(z);
        byte b = this.H3;
        if (b == 1 && (w24Var = r44Var.J) != null) {
            if (e44Var.getSelectedCategory() != null) {
                z2 = false;
            }
            w24Var.n(z2);
        } else if (b == 0 && (e24Var = r44Var.C0) != null) {
            if (e44Var.getSelectedCategory() != null) {
                z2 = false;
            }
            e24Var.p0 = z2;
            e24Var.invalidate();
        }
        f44Var.g(false);
    }
}
