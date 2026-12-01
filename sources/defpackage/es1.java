package defpackage;

import android.content.Context;
public final class es1 extends uv1 {
    public final ov1 N;

    public es1(ov1 ov1Var, Context context, vsb vsbVar, yq1 yq1Var, wl0 wl0Var) {
        super(context, vsbVar, yq1Var, wl0Var);
        this.N = ov1Var;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        super.setVisibility(i);
        mqf mqfVar = this.N.Bd;
        boolean z2 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getMeasuredWidth() > 0) {
            z2 = true;
        }
        mqfVar.s(3, z, z2);
    }
}
