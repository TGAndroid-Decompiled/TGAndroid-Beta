package defpackage;

import android.content.Context;
import android.view.View;
public final class oh9 extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        ph9 ph9Var = (ph9) view;
        mk0 mk0Var = (mk0) tacVar.H;
        ph9Var.a = mk0Var;
        ph9Var.F = (nh9) tacVar.I;
        ph9Var.c(mk0Var);
        ph9Var.h();
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        ph9 ph9Var = new ph9(i, kqbVar, context);
        ph9Var.setBackground(new dj9(pqb.v0(pqb.d6, kqbVar)));
        return ph9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
