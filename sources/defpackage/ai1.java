package defpackage;

import android.content.Context;
public final class ai1 extends bm5 {
    public final od6 r;

    public ai1(Context context, ule uleVar) {
        super(context, uleVar);
        int i;
        od6 od6Var = new od6(context, uleVar);
        this.r = od6Var;
        od6Var.setTextSize(1, 14.0f);
        ane.X(od6Var, yle.t6, uleVar);
        ane.G(od6Var, yle.F6, uleVar);
        od6Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
        if (fj6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        addView(od6Var, euh.d(-2, -2.0f, i | 48, 10.0f, 14.0f, 10.0f, 0.0f));
    }
}
