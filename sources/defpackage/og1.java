package defpackage;

import android.content.Context;
public final class og1 extends oh5 {
    public final v86 r;

    public og1(Context context, trb trbVar) {
        super(context, trbVar);
        int i;
        v86 v86Var = new v86(context, trbVar);
        this.r = v86Var;
        v86Var.setTextSize(1, 14.0f);
        vsb.X(v86Var, xrb.z6, trbVar);
        vsb.G(v86Var, xrb.L6, trbVar);
        v86Var.setPadding(hl.M(4.0f), 0, hl.M(4.0f), 0);
        if (xd6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        addView(v86Var, rwe.d(-2, -2.0f, i | 48, 10.0f, 14.0f, 10.0f, 0.0f));
    }
}
