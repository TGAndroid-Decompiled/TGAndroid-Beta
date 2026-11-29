package defpackage;

import android.content.Context;
import android.view.View;
public final class ac extends dbc {
    static {
        dbc.h(new dbc());
    }

    public static ebc i(int i, String str, String str2) {
        ebc K = ebc.K(ac.class);
        K.k = i;
        K.m = str;
        K.n = str2;
        return K;
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        ((bc) view).a(ebcVar.k, ebcVar.m, ebcVar.n);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new bc(wqbVar, context, false);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
