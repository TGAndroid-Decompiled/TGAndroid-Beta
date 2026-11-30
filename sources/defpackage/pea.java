package defpackage;

import android.content.Context;
import android.view.View;
public final class pea extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        Object obj = tacVar.H;
        if (obj instanceof ku8) {
            ku8 ku8Var = (ku8) obj;
            ((rea) view).b(tacVar.m, ku8Var.d, ku8Var.e, z);
        } else if (obj instanceof pd7) {
            ((rea) view).a(tacVar.m, ((pd7) obj).b, true, z);
        }
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new rea(context);
    }
}
