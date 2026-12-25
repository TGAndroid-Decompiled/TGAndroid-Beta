package defpackage;

import android.content.Context;
public final class nu1 extends dy1 {
    public final wx1 Q;

    public nu1(wx1 wx1Var, Context context, z6c z6cVar, it1 it1Var, jo0 jo0Var) {
        super(context, z6cVar, it1Var, jo0Var);
        this.Q = wx1Var;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        super.setVisibility(i);
        l7g l7gVar = this.Q.Rd;
        boolean z2 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getMeasuredWidth() > 0) {
            z2 = true;
        }
        l7gVar.s(3, z, z2);
    }
}
