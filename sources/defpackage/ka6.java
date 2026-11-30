package defpackage;

import android.content.Context;
import android.view.View;
public final class ka6 extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        ((la6) view).set((qa6) tacVar.H);
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        la6 la6Var = new la6(i, context, false);
        la6Var.setLayoutParams(new z99(-2, -2));
        return la6Var;
    }

    @Override
    public final boolean e(tac tacVar, tac tacVar2) {
        if (tacVar.H == tacVar2.H) {
            return true;
        }
        return false;
    }
}
