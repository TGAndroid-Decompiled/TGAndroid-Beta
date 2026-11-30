package defpackage;

import android.content.Context;
public final class tr1 extends iv1 {
    public final cv1 N;

    public tr1(cv1 cv1Var, Context context, kqb kqbVar, mq1 mq1Var, ll0 ll0Var) {
        super(context, kqbVar, mq1Var, ll0Var);
        this.N = cv1Var;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        super.setVisibility(i);
        vnf vnfVar = this.N.yd;
        boolean z2 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getMeasuredWidth() > 0) {
            z2 = true;
        }
        vnfVar.s(3, z, z2);
    }
}
