package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
public final class bp4 {
    public final LinearLayout a;
    public final int b;
    public final int c;
    public final Context d;
    public final cp4 e;

    public bp4(cp4 cp4Var, Context context, int i) {
        this.e = cp4Var;
        this.d = context;
        this.b = i;
        int M = ol.M(18.0f);
        this.c = M;
        ep4 ep4Var = cp4Var.Q;
        ro4 ro4Var = ep4.p;
        LinearLayout b = ep4Var.b(context, null, true, false, false);
        b.setPadding(M, 0, M, 0);
        this.a = b;
    }
}
