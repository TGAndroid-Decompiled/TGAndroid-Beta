package defpackage;

import android.content.Context;
public final class lh1 extends xi5 {
    public final aa6 r;

    public lh1(Context context, wue wueVar) {
        super(context, wueVar);
        int i;
        aa6 aa6Var = new aa6(context, wueVar);
        this.r = aa6Var;
        aa6Var.setTextSize(1, 14.0f);
        bwe.X(aa6Var, ave.t6, wueVar);
        bwe.G(aa6Var, ave.F6, wueVar);
        aa6Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
        if (rf6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        addView(aa6Var, g2i.d(-2, -2.0f, i | 48, 10.0f, 14.0f, 10.0f, 0.0f));
    }
}
