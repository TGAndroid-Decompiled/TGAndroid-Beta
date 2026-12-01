package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
public final class io4 {
    public final LinearLayout a;
    public final int b;
    public final int c;
    public final Context d;
    public final jo4 e;

    public io4(jo4 jo4Var, Context context, int i) {
        this.e = jo4Var;
        this.d = context;
        this.b = i;
        int M = gl.M(18.0f);
        this.c = M;
        lo4 lo4Var = jo4Var.Q;
        yn4 yn4Var = lo4.p;
        LinearLayout b = lo4Var.b(context, null, true, false, false);
        b.setPadding(M, 0, M, 0);
        this.a = b;
    }
}
