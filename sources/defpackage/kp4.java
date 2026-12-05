package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
public final class kp4 {
    public final LinearLayout a;
    public final int b;
    public final int c;
    public final Context d;
    public final lp4 e;

    public kp4(lp4 lp4Var, Context context, int i) {
        this.e = lp4Var;
        this.d = context;
        this.b = i;
        int M = pl.M(18.0f);
        this.c = M;
        np4 np4Var = lp4Var.Q;
        ap4 ap4Var = np4.p;
        LinearLayout b = np4Var.b(context, null, true, false, false);
        b.setPadding(M, 0, M, 0);
        this.a = b;
    }
}
