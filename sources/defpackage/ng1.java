package defpackage;

import android.content.Context;
import android.view.View;
public final class ng1 extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        og1 og1Var = (og1) view;
        CharSequence charSequence = tacVar.m;
        CharSequence charSequence2 = tacVar.n;
        og1Var.setText(charSequence);
        og1Var.r.setText(charSequence2);
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new og1(context, kqbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
