package defpackage;

import android.content.Context;
import android.view.View;
public final class mj9 extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        nj9 nj9Var = (nj9) view;
        hm0 hm0Var = (hm0) affVar.H;
        nj9Var.a = hm0Var;
        nj9Var.I = (lj9) affVar.I;
        nj9Var.c(hm0Var);
        nj9Var.j();
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        nj9 nj9Var = new nj9(i, wueVar, context);
        nj9Var.setBackground(new wk9(ave.u0(ave.X5, wueVar)));
        return nj9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
