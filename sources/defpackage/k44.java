package defpackage;

import android.content.Context;
import android.view.View;
public final class k44 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        l44 l44Var = (l44) view;
        l44Var.n = (rfc) ebcVar.H;
        l44Var.r = ebcVar;
        l44Var.b(ebcVar.A, false);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new l44(context, wqbVar);
    }
}
