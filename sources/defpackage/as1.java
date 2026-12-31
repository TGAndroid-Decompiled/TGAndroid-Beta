package defpackage;

import android.content.Context;
public final class as1 extends dv1 {
    public final wu1 Q;

    public as1(wu1 wu1Var, Context context, wue wueVar, ar1 ar1Var, en0 en0Var) {
        super(context, wueVar, ar1Var, en0Var);
        this.Q = wu1Var;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        super.setVisibility(i);
        nti ntiVar = this.Q.Sd;
        boolean z2 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getMeasuredWidth() > 0) {
            z2 = true;
        }
        ntiVar.s(3, z, z2);
    }
}
