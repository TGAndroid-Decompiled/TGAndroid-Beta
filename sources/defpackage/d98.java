package defpackage;

import android.content.Context;
import android.view.View;
public final class d98 extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        e98 e98Var = (e98) view;
        etc etcVar = (etc) affVar.H;
        y15 y15Var = e98Var.h;
        u15 u15Var = e98Var.e;
        e98Var.a = etcVar.gift.id;
        e98Var.setPadding(0, 0, 0, 0);
        e98Var.c(roe.b(etcVar.gift), etcVar.gift);
        e98Var.b = (twc) l0b.i(etcVar.gift.attributes, twc.class);
        e98Var.c = (zwc) l0b.i(etcVar.gift.attributes, zwc.class);
        u15Var.d(e98Var.b);
        u15Var.e(e98Var.c);
        if (y15Var != null) {
            y15Var.setBackdrop(e98Var.b);
            String concat = "#".concat(rf6.E(etcVar.gift.num, ','));
            y15Var.b = concat;
            y15Var.a.h(9, concat, false);
        }
        e98Var.b(affVar.e, false);
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new e98(wueVar, context, true);
    }
}
