package defpackage;

import android.content.Context;
import android.view.View;
public final class a22 extends zef {
    static {
        zef.h(new zef());
    }

    public static aff i(CharSequence charSequence, String str) {
        aff M = aff.M(a22.class);
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        b22 b22Var = (b22) view;
        CharSequence charSequence = affVar.m;
        CharSequence charSequence2 = affVar.n;
        b22Var.b.setText(charSequence);
        b22Var.c.setText(charSequence2);
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new b22(context, wueVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
