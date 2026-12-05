package defpackage;

import android.content.Context;
public final class nh1 extends pj5 {
    public final ya6 r;

    public nh1(Context context, hvb hvbVar) {
        super(context, hvbVar);
        int i;
        ya6 ya6Var = new ya6(context, hvbVar);
        this.r = ya6Var;
        ya6Var.setTextSize(1, 14.0f);
        jwb.X(ya6Var, lvb.z6, hvbVar);
        jwb.G(ya6Var, lvb.L6, hvbVar);
        ya6Var.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
        if (ag6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        addView(ya6Var, j0f.d(-2, -2.0f, i | 48, 10.0f, 14.0f, 10.0f, 0.0f));
    }
}
