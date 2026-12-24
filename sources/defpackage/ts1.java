package defpackage;

import android.content.Context;
public final class ts1 extends gw1 {
    public final zv1 N;

    public ts1(zv1 zv1Var, Context context, k0c k0cVar, mr1 mr1Var, sm0 sm0Var) {
        super(context, k0cVar, mr1Var, sm0Var);
        this.N = zv1Var;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        super.setVisibility(i);
        kzf kzfVar = this.N.Md;
        boolean z2 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getMeasuredWidth() > 0) {
            z2 = true;
        }
        kzfVar.s(3, z, z2);
    }
}
