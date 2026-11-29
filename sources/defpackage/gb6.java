package defpackage;

import android.content.Context;
import android.view.View;
public final class gb6 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        ((hb6) view).set((mb6) ebcVar.H);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        hb6 hb6Var = new hb6(i, context, false);
        hb6Var.setLayoutParams(new ja9(-2, -2));
        return hb6Var;
    }

    @Override
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        if (ebcVar.H == ebcVar2.H) {
            return true;
        }
        return false;
    }
}
