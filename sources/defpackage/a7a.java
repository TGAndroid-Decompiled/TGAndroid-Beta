package defpackage;

import android.content.Context;
import android.view.View;
public final class a7a extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        b7a b7aVar = (b7a) view;
        b7aVar.setUser((s8d) affVar.H);
        b7aVar.c(affVar.e, false);
        b7aVar.setDivider(z);
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new b7a(context, true, false, wueVar, false);
    }
}
