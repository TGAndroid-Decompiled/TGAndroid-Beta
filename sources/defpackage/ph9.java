package defpackage;

import android.content.Context;
import android.view.View;
public final class ph9 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        ((qh9) view).i((ml0) ebcVar.H, (bl9) ebcVar.I);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        qh9 qh9Var = new qh9(i, wqbVar, context);
        qh9Var.setBackground(new nj9(brb.v0(brb.d6, wqbVar)));
        return qh9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
