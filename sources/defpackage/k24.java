package defpackage;

import android.content.Context;
public final class k24 extends i5b {
    public final byte H3;
    public final l24 I3;

    public k24(l24 l24Var, Context context, int i, kqb kqbVar, int i2) {
        super(i, kqbVar, context);
        this.I3 = l24Var;
        this.H3 = i2;
    }

    @Override
    public final boolean E1() {
        return l96.e(8200);
    }

    @Override
    public final void K1(int i) {
        boolean z;
        k04 k04Var;
        c14 c14Var;
        super.K1(i);
        l24 l24Var = this.I3;
        x24 x24Var = l24Var.H;
        k24 k24Var = l24Var.r;
        boolean z2 = true;
        if (k24Var.getSelectedCategory() == null) {
            z = true;
        } else {
            z = false;
        }
        int i2 = x24.U2;
        x24Var.L(z);
        byte b = this.H3;
        if (b == 1 && (c14Var = x24Var.J) != null) {
            if (k24Var.getSelectedCategory() != null) {
                z2 = false;
            }
            c14Var.n(z2);
        } else if (b == 0 && (k04Var = x24Var.C0) != null) {
            if (k24Var.getSelectedCategory() != null) {
                z2 = false;
            }
            k04Var.p0 = z2;
            k04Var.invalidate();
        }
        l24Var.g(false);
    }
}
