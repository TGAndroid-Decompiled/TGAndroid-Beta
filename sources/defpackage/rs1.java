package defpackage;

import android.content.Context;
public final class rs1 extends hw1 {
    public final bw1 N;

    public rs1(bw1 bw1Var, Context context, hvb hvbVar, lr1 lr1Var, jm0 jm0Var) {
        super(context, hvbVar, lr1Var, jm0Var);
        this.N = bw1Var;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        super.setVisibility(i);
        etf etfVar = this.N.Gd;
        boolean z2 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getMeasuredWidth() > 0) {
            z2 = true;
        }
        etfVar.s(3, z, z2);
    }
}
