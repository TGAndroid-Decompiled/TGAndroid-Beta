package defpackage;

import android.content.Context;
import android.view.View;
public final class a22 extends sac {
    static {
        sac.h(new sac());
    }

    public static tac i(CharSequence charSequence, String str) {
        tac K = tac.K(a22.class);
        K.m = str;
        K.n = charSequence;
        return K;
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        b22 b22Var = (b22) view;
        CharSequence charSequence = tacVar.m;
        CharSequence charSequence2 = tacVar.n;
        b22Var.b.setText(charSequence);
        b22Var.c.setText(charSequence2);
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new b22(context, kqbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
