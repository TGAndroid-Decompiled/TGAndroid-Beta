package defpackage;

import android.content.Context;
public final class oh1 extends hj5 {
    public final oa6 r;

    public oh1(Context context, stb stbVar) {
        super(context, stbVar);
        int i;
        oa6 oa6Var = new oa6(context, stbVar);
        this.r = oa6Var;
        oa6Var.setTextSize(1, 14.0f);
        uub.X(oa6Var, wtb.z6, stbVar);
        uub.G(oa6Var, wtb.L6, stbVar);
        oa6Var.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
        if (qf6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        addView(oa6Var, sye.d(-2, -2.0f, i | 48, 10.0f, 14.0f, 10.0f, 0.0f));
    }
}
