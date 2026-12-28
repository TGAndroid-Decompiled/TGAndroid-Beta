package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
public final class ar4 {
    public final LinearLayout a;
    public final int b;
    public final int c;
    public final Context d;
    public final br4 e;

    public ar4(br4 br4Var, Context context, int i) {
        this.e = br4Var;
        this.d = context;
        this.b = i;
        int M = nm.M(18.0f);
        this.c = M;
        dr4 dr4Var = br4Var.Q;
        pq4 pq4Var = dr4.p;
        LinearLayout b = dr4Var.b(context, null, true, false, false);
        b.setPadding(M, 0, M, 0);
        this.a = b;
    }
}
