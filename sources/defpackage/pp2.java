package defpackage;

import android.content.Context;
import android.view.View;
public final class pp2 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        long j = ebcVar.C;
        ((qp2) view).a((int) j, (int) (j >>> 32), ebcVar.k, ebcVar.m, ebcVar.o, ebcVar.r);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new qp2(wqbVar, context, false);
    }
}
