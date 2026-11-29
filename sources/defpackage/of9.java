package defpackage;

import android.content.Context;
import android.view.View;
public final class of9 extends dbc {
    static {
        dbc.h(new dbc());
    }

    public static ebc i(String str) {
        ebc K = ebc.K(of9.class);
        K.m = str;
        return K;
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        ((pf9) view).set(ebcVar.m);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new pf9(context, wqbVar);
    }
}
