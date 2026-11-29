package defpackage;

import android.content.Context;
import android.view.View;
public final class m84 extends dbc {
    static {
        dbc.h(new dbc());
    }

    public static ebc i(String str, CharSequence charSequence, int i) {
        ebc K = ebc.K(m84.class);
        K.b = false;
        K.A = i;
        K.m = str;
        K.n = charSequence;
        return K;
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        ((n84) view).a(ebcVar.A, ebcVar.m, ebcVar.n);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new n84(0, wqbVar, context);
    }
}
