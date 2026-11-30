package defpackage;

import android.content.Context;
import android.view.View;
public final class aea extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        ((bea) view).set(tacVar.A);
    }

    @Override
    public final boolean c(tac tacVar, tac tacVar2) {
        if (tacVar.A == tacVar2.A) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new bea(context, kqbVar);
    }

    @Override
    public final boolean e(tac tacVar, tac tacVar2) {
        if (tacVar.d == tacVar2.d) {
            return true;
        }
        return false;
    }
}
