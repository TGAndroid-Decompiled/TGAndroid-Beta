package defpackage;

import android.content.Context;
import android.view.View;
public final class hr0 extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        ir0 ir0Var = (ir0) view;
        k7c k7cVar = (k7c) tacVar.H;
        ir0Var.a.setText(k7cVar.b);
        ir0Var.b.setText(k7cVar.c);
        if (ir0Var.c != z) {
            ir0Var.invalidate();
        }
        ir0Var.c = z;
        ir0Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new ir0(context);
    }
}
