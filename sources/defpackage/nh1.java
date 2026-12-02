package defpackage;

import android.content.Context;
public final class nh1 extends gj5 {
    public final na6 r;

    public nh1(Context context, stb stbVar) {
        super(context, stbVar);
        int i;
        na6 na6Var = new na6(context, stbVar);
        this.r = na6Var;
        na6Var.setTextSize(1, 14.0f);
        vub.X(na6Var, xtb.z6, stbVar);
        vub.G(na6Var, xtb.L6, stbVar);
        na6Var.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
        if (pf6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        addView(na6Var, tye.d(-2, -2.0f, i | 48, 10.0f, 14.0f, 10.0f, 0.0f));
    }
}
