package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
public final class ln4 {
    public final LinearLayout a;
    public final int b;
    public final int c;
    public final Context d;
    public final mn4 e;

    public ln4(mn4 mn4Var, Context context, int i) {
        this.e = mn4Var;
        this.d = context;
        this.b = i;
        int L = hm.L(18.0f);
        this.c = L;
        on4 on4Var = mn4Var.Q;
        bn4 bn4Var = on4.p;
        LinearLayout b = on4Var.b(context, null, true, false, false);
        b.setPadding(L, 0, L, 0);
        this.a = b;
    }
}
