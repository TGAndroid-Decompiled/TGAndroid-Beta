package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
public final class po4 {
    public final LinearLayout a;
    public final int b;
    public final int c;
    public final Context d;
    public final qo4 e;

    public po4(qo4 qo4Var, Context context, int i) {
        this.e = qo4Var;
        this.d = context;
        this.b = i;
        int M = pm.M(18.0f);
        this.c = M;
        so4 so4Var = qo4Var.Q;
        eo4 eo4Var = so4.p;
        LinearLayout b = so4Var.b(context, null, true, false, false);
        b.setPadding(M, 0, M, 0);
        this.a = b;
    }
}
