package defpackage;

import android.content.Context;
public final class ss1 extends iw1 {
    public final cw1 N;

    public ss1(cw1 cw1Var, Context context, stb stbVar, mr1 mr1Var, jm0 jm0Var) {
        super(context, stbVar, mr1Var, jm0Var);
        this.N = cw1Var;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        super.setVisibility(i);
        prf prfVar = this.N.Bd;
        boolean z2 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getMeasuredWidth() > 0) {
            z2 = true;
        }
        prfVar.s(3, z, z2);
    }
}
