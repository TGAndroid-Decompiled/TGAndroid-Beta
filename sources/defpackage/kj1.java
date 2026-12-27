package defpackage;

import android.content.Context;
public final class kj1 extends or5 {
    public final pj6 r;

    public kj1(Context context, krd krdVar) {
        super(context, krdVar);
        int i;
        pj6 pj6Var = new pj6(context, krdVar);
        this.r = pj6Var;
        pj6Var.setTextSize(1, 14.0f);
        qsd.X(pj6Var, ord.t6, krdVar);
        qsd.G(pj6Var, ord.F6, krdVar);
        pj6Var.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
        if (qo6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        addView(pj6Var, tzg.d(-2, -2.0f, i | 48, 10.0f, 14.0f, 10.0f, 0.0f));
    }
}
