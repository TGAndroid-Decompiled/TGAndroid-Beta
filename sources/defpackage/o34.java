package defpackage;

import android.content.Context;
import android.view.View;
public final class o34 extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        p34 p34Var = (p34) view;
        p34Var.n = (gfc) tacVar.H;
        p34Var.r = tacVar;
        p34Var.b(tacVar.A, false);
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new p34(context, kqbVar);
    }
}
