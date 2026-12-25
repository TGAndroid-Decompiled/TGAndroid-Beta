package defpackage;

import android.content.Context;
public final class oj1 extends tr5 {
    public final tj6 r;

    public oj1(Context context, z6c z6cVar) {
        super(context, z6cVar);
        int i;
        tj6 tj6Var = new tj6(context, z6cVar);
        this.r = tj6Var;
        tj6Var.setTextSize(1, 14.0f);
        f8c.X(tj6Var, d7c.t6, z6cVar);
        f8c.G(tj6Var, d7c.F6, z6cVar);
        tj6Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
        if (uo6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        addView(tj6Var, eff.d(-2, -2.0f, i | 48, 10.0f, 14.0f, 10.0f, 0.0f));
    }
}
