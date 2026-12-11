package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
public final class qp4 {
    public final LinearLayout a;
    public final int b;
    public final int c;
    public final Context d;
    public final rp4 e;

    public qp4(rp4 rp4Var, Context context, int i) {
        this.e = rp4Var;
        this.d = context;
        this.b = i;
        int M = am.M(18.0f);
        this.c = M;
        tp4 tp4Var = rp4Var.Q;
        fp4 fp4Var = tp4.p;
        LinearLayout b = tp4Var.b(context, null, true, false, false);
        b.setPadding(M, 0, M, 0);
        this.a = b;
    }
}
