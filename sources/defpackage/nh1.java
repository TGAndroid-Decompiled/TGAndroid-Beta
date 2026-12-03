package defpackage;

import android.content.Context;
public final class nh1 extends fj5 {
    public final ma6 r;

    public nh1(Context context, rtb rtbVar) {
        super(context, rtbVar);
        int i;
        ma6 ma6Var = new ma6(context, rtbVar);
        this.r = ma6Var;
        ma6Var.setTextSize(1, 14.0f);
        uub.X(ma6Var, wtb.z6, rtbVar);
        uub.G(ma6Var, wtb.L6, rtbVar);
        ma6Var.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
        if (of6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        addView(ma6Var, sye.d(-2, -2.0f, i | 48, 10.0f, 14.0f, 10.0f, 0.0f));
    }
}
