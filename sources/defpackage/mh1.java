package defpackage;

import android.content.Context;
public final class mh1 extends fh5 {
    public final n86 r;

    public mh1(Context context, wqb wqbVar) {
        super(context, wqbVar);
        int i;
        n86 n86Var = new n86(context, wqbVar);
        this.r = n86Var;
        n86Var.setTextSize(1, 14.0f);
        asb.X(n86Var, brb.z6, wqbVar);
        asb.G(n86Var, brb.L6, wqbVar);
        n86Var.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
        if (nd6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        addView(n86Var, dve.d(-2, -2.0f, i | 48, 10.0f, 14.0f, 10.0f, 0.0f));
    }
}
