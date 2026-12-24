package defpackage;

import android.content.Context;
public final class qj1 extends xr5 {
    public final vj6 r;

    public qj1(Context context, h8c h8cVar) {
        super(context, h8cVar);
        int i;
        vj6 vj6Var = new vj6(context, h8cVar);
        this.r = vj6Var;
        vj6Var.setTextSize(1, 14.0f);
        n9c.X(vj6Var, l8c.t6, h8cVar);
        n9c.G(vj6Var, l8c.F6, h8cVar);
        vj6Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
        if (xo6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        addView(vj6Var, mgf.d(-2, -2.0f, i | 48, 10.0f, 14.0f, 10.0f, 0.0f));
    }
}
