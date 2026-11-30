package defpackage;

import android.content.Context;
import android.view.View;
public final class di9 extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        ei9 ei9Var = (ei9) view;
        mk0 mk0Var = (mk0) tacVar.H;
        ei9Var.a = mk0Var;
        ei9Var.w = (vj9) tacVar.I;
        ei9Var.x = sc6.a0;
        ei9Var.c(mk0Var);
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new ei9(context, kqbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
