package defpackage;

import android.content.Context;
public final class lu1 extends nr0 {
    public final pu1 M;

    public lu1(pu1 pu1Var, Context context, int i, yxb yxbVar) {
        super(i, yxbVar, context);
        this.M = pu1Var;
    }

    @Override
    public final int getSideMenuWidth() {
        gw1 gw1Var = this.M.R;
        int i = gw1.Pd;
        return gw1Var.l7();
    }
}
