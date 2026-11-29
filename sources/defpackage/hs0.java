package defpackage;

import android.content.Context;
import android.view.View;
public final class hs0 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        is0 is0Var = (is0) view;
        u7c u7cVar = (u7c) ebcVar.H;
        is0Var.a.setText(u7cVar.b);
        is0Var.b.setText(u7cVar.c);
        if (is0Var.c != z) {
            is0Var.invalidate();
        }
        is0Var.c = z;
        is0Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new is0(context);
    }
}
