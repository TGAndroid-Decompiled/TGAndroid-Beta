package defpackage;

import android.content.Context;
import android.view.View;
public final class s74 extends sac {
    static {
        sac.h(new sac());
    }

    public static tac i(String str, CharSequence charSequence, int i) {
        tac K = tac.K(s74.class);
        K.b = false;
        K.A = i;
        K.m = str;
        K.n = charSequence;
        return K;
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        ((t74) view).a(tacVar.A, tacVar.m, tacVar.n);
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new t74(0, kqbVar, context);
    }
}
