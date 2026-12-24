package defpackage;

import android.content.Context;
public final class vh1 extends jm5 {
    public final ud6 r;

    public vh1(Context context, k0c k0cVar) {
        super(context, k0cVar);
        int i;
        ud6 ud6Var = new ud6(context, k0cVar);
        this.r = ud6Var;
        ud6Var.setTextSize(1, 14.0f);
        r1c.X(ud6Var, p0c.t6, k0cVar);
        r1c.G(ud6Var, p0c.F6, k0cVar);
        ud6Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        if (wi6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        addView(ud6Var, n6f.d(-2, -2.0f, i | 48, 10.0f, 14.0f, 10.0f, 0.0f));
    }
}
