package defpackage;

import android.content.Context;
public final class rs1 extends fw1 {
    public final zv1 N;

    public rs1(zv1 zv1Var, Context context, wqb wqbVar, kr1 kr1Var, lm0 lm0Var) {
        super(context, wqbVar, kr1Var, lm0Var);
        this.N = zv1Var;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        super.setVisibility(i);
        hof hofVar = this.N.Ad;
        boolean z2 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getMeasuredWidth() > 0) {
            z2 = true;
        }
        hofVar.s(3, z, z2);
    }
}
