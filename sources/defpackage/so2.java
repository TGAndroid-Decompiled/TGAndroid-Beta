package defpackage;

import android.content.Context;
import android.view.View;
public final class so2 extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        long j = tacVar.C;
        ((to2) view).a((int) j, (int) (j >>> 32), tacVar.k, tacVar.m, tacVar.o, tacVar.r);
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new to2(kqbVar, context, false);
    }
}
