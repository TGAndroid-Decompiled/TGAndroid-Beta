package defpackage;

import android.content.Context;
public final class ct1 extends qw1 {
    public final kw1 N;

    public ct1(kw1 kw1Var, Context context, iwb iwbVar, wr1 wr1Var, sm0 sm0Var) {
        super(context, iwbVar, wr1Var, sm0Var);
        this.N = kw1Var;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        super.setVisibility(i);
        duf dufVar = this.N.Gd;
        boolean z2 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getMeasuredWidth() > 0) {
            z2 = true;
        }
        dufVar.s(3, z, z2);
    }
}
