package defpackage;

import android.content.Context;
import android.view.View;
public final class mi9 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        ni9 ni9Var = (ni9) view;
        ml0 ml0Var = (ml0) ebcVar.H;
        ni9Var.a = ml0Var;
        ni9Var.w = (fk9) ebcVar.I;
        ni9Var.x = nd6.a0;
        ni9Var.c(ml0Var);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new ni9(context, wqbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
