package defpackage;

import android.content.Context;
import android.view.View;
public final class hh9 extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        ((ih9) view).h((mk0) tacVar.H, (rk9) tacVar.I);
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        ih9 ih9Var = new ih9(i, kqbVar, context);
        ih9Var.setBackground(new dj9(pqb.v0(pqb.d6, kqbVar)));
        return ih9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
