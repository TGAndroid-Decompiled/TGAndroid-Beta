package defpackage;

import android.content.Context;
public final class v74 extends lkb {
    public final byte L3;
    public final w74 M3;

    public v74(w74 w74Var, Context context, int i, f6c f6cVar, int i2) {
        super(i, f6cVar, context);
        this.M3 = w74Var;
        this.L3 = i2;
    }

    @Override
    public final boolean I1() {
        return fk6.e(8200);
    }

    @Override
    public final void O1(int i) {
        boolean z;
        w54 w54Var;
        o64 o64Var;
        super.O1(i);
        w74 w74Var = this.M3;
        i84 i84Var = w74Var.K;
        v74 v74Var = w74Var.r;
        boolean z2 = true;
        if (v74Var.getSelectedCategory() == null) {
            z = true;
        } else {
            z = false;
        }
        int i2 = i84.W2;
        i84Var.K(z);
        byte b = this.L3;
        if (b == 1 && (o64Var = i84Var.M) != null) {
            if (v74Var.getSelectedCategory() != null) {
                z2 = false;
            }
            o64Var.n(z2);
        } else if (b == 0 && (w54Var = i84Var.F0) != null) {
            if (v74Var.getSelectedCategory() != null) {
                z2 = false;
            }
            w54Var.s0 = z2;
            w54Var.invalidate();
        }
        w74Var.g(false);
    }
}
