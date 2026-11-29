package defpackage;

import android.content.Context;
import android.view.View;
public final class vea extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        Object obj = ebcVar.H;
        if (obj instanceof tu8) {
            tu8 tu8Var = (tu8) obj;
            ((xea) view).b(ebcVar.m, tu8Var.d, tu8Var.e, z);
        } else if (obj instanceof le7) {
            ((xea) view).a(ebcVar.m, ((le7) obj).b, true, z);
        }
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new xea(context);
    }
}
