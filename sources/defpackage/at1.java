package defpackage;

import android.content.Context;
public final class at1 extends nw1 {
    public final gw1 N;

    public at1(gw1 gw1Var, Context context, ayb aybVar, sr1 sr1Var, tm0 tm0Var) {
        super(context, aybVar, sr1Var, tm0Var);
        this.N = gw1Var;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        super.setVisibility(i);
        awf awfVar = this.N.Jd;
        boolean z2 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getMeasuredWidth() > 0) {
            z2 = true;
        }
        awfVar.s(3, z, z2);
    }
}
