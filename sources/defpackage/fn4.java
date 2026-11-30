package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
public final class fn4 {
    public final LinearLayout a;
    public final int b;
    public final int c;
    public final Context d;
    public final gn4 e;

    public fn4(gn4 gn4Var, Context context, int i) {
        this.e = gn4Var;
        this.d = context;
        this.b = i;
        int M = gl.M(18.0f);
        this.c = M;
        in4 in4Var = gn4Var.Q;
        vm4 vm4Var = in4.p;
        LinearLayout b = in4Var.b(context, null, true, false, false);
        b.setPadding(M, 0, M, 0);
        this.a = b;
    }
}
