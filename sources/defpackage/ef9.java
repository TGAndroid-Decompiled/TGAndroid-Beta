package defpackage;

import android.content.Context;
import android.view.View;
public final class ef9 extends sac {
    static {
        sac.h(new sac());
    }

    public static tac i(String str) {
        tac K = tac.K(ef9.class);
        K.m = str;
        return K;
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        ((ff9) view).set(tacVar.m);
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new ff9(context, kqbVar);
    }
}
