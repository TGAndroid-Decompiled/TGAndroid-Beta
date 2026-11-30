package defpackage;

import android.content.Context;
public final class og1 extends kg5 {
    public final s76 r;

    public og1(Context context, kqb kqbVar) {
        super(context, kqbVar);
        int i;
        s76 s76Var = new s76(context, kqbVar);
        this.r = s76Var;
        s76Var.setTextSize(1, 14.0f);
        nrb.X(s76Var, pqb.z6, kqbVar);
        nrb.G(s76Var, pqb.L6, kqbVar);
        s76Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
        if (sc6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        addView(s76Var, que.d(-2, -2.0f, i | 48, 10.0f, 14.0f, 10.0f, 0.0f));
    }
}
