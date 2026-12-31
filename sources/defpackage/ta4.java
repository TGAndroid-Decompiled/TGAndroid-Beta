package defpackage;

import android.content.Context;
import android.view.View;
public final class ta4 extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        ua4 ua4Var = (ua4) view;
        ua4Var.a((szc) affVar.H, z, affVar.u, false);
        ua4Var.f.a(affVar.u, false);
        ua4Var.setAddOnClickListener(affVar.E);
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new ua4(context, wueVar);
    }
}
