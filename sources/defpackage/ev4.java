package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
public final class ev4 {
    public final LinearLayout a;
    public final int b;
    public final int c;
    public final Context d;
    public final fv4 e;

    public ev4(fv4 fv4Var, Context context, int i) {
        this.e = fv4Var;
        this.d = context;
        this.b = i;
        int M = cn.M(18.0f);
        this.c = M;
        hv4 hv4Var = fv4Var.Q;
        tu4 tu4Var = hv4.p;
        LinearLayout b = hv4Var.b(context, null, true, false, false);
        b.setPadding(M, 0, M, 0);
        this.a = b;
    }
}
