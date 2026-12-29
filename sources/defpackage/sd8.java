package defpackage;

import android.content.Context;
import android.view.View;
public final class sd8 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        td8 td8Var = (td8) view;
        voc vocVar = (voc) v6fVar.H;
        r45 r45Var = td8Var.h;
        n45 n45Var = td8Var.e;
        td8Var.a = vocVar.gift.id;
        td8Var.setPadding(0, 0, 0, 0);
        td8Var.c(vocVar.gift.getDocument(), vocVar.gift);
        td8Var.b = (jsc) h7b.i(vocVar.gift.attributes, jsc.class);
        td8Var.c = (psc) h7b.i(vocVar.gift.attributes, psc.class);
        n45Var.d(td8Var.b);
        n45Var.e(td8Var.c);
        if (r45Var != null) {
            r45Var.setBackdrop(td8Var.b);
            String concat = "#".concat(fj6.E(vocVar.gift.num, ','));
            r45Var.b = concat;
            r45Var.a.h(9, concat, false);
        }
        td8Var.b(v6fVar.e, false);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new td8(uleVar, context, true);
    }
}
