package defpackage;

import android.app.Activity;
import android.content.Context;
public final class pf1 extends tf1 {
    public final byte K = 1;
    public final lc9 L;

    public pf1(qf1 qf1Var, Activity activity, stb stbVar) {
        super(activity, stbVar);
        this.L = qf1Var;
        this.a = true;
    }

    @Override
    public final String getUsernameEditable() {
        byte b = this.K;
        lc9 lc9Var = this.L;
        switch (b) {
            case 0:
                return ((qf1) lc9Var).c.r;
            default:
                l7 l7Var = ((ib2) lc9Var).c.i3.b;
                if (l7Var == null) {
                    return null;
                }
                return l7Var.getText().toString();
        }
    }

    public pf1(ib2 ib2Var, Context context, stb stbVar) {
        super(context, stbVar);
        this.L = ib2Var;
    }
}
