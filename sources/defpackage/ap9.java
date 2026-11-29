package defpackage;

import android.content.Context;
import android.view.View;
public final class ap9 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        ((cp9) view).d((ml0) ebcVar.H, (zo9) ebcVar.I, ebcVar.s);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        cp9 cp9Var = new cp9(context, wqbVar);
        cp9Var.setBackground(new nj9(brb.v0(brb.d6, wqbVar)));
        return cp9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
