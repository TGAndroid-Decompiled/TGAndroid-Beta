package defpackage;

import android.content.Context;
public final class at1 extends nw1 {
    public final hw1 N;

    public at1(hw1 hw1Var, Context context, ewb ewbVar, ur1 ur1Var, tm0 tm0Var) {
        super(context, ewbVar, ur1Var, tm0Var);
        this.N = hw1Var;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        super.setVisibility(i);
        vtf vtfVar = this.N.Kd;
        boolean z2 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getMeasuredWidth() > 0) {
            z2 = true;
        }
        vtfVar.s(3, z, z2);
    }
}
