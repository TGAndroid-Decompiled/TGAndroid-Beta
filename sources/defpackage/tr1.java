package defpackage;

import android.content.Context;
public final class tr1 extends iv1 {
    public final cv1 N;

    public tr1(cv1 cv1Var, Context context, trb trbVar, mq1 mq1Var, ll0 ll0Var) {
        super(context, trbVar, mq1Var, ll0Var);
        this.N = cv1Var;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        super.setVisibility(i);
        npf npfVar = this.N.Bd;
        boolean z2 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getMeasuredWidth() > 0) {
            z2 = true;
        }
        npfVar.s(3, z, z2);
    }
}
