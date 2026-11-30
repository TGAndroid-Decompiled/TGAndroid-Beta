package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
public final class kn4 {
    public final LinearLayout a;
    public final int b;
    public final int c;
    public final Context d;
    public final ln4 e;

    public kn4(ln4 ln4Var, Context context, int i) {
        this.e = ln4Var;
        this.d = context;
        this.b = i;
        int M = hl.M(18.0f);
        this.c = M;
        nn4 nn4Var = ln4Var.Q;
        an4 an4Var = nn4.p;
        LinearLayout b = nn4Var.b(context, null, true, false, false);
        b.setPadding(M, 0, M, 0);
        this.a = b;
    }
}
