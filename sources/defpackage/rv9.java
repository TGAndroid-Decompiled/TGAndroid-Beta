package defpackage;

import android.content.Context;
import android.view.View;
public final class rv9 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        sv9 sv9Var = (sv9) view;
        mn0 mn0Var = (mn0) yrcVar.H;
        sv9Var.a = mn0Var;
        sv9Var.I = (qv9) yrcVar.I;
        sv9Var.c(mn0Var);
        sv9Var.j();
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        sv9 sv9Var = new sv9(i, z6cVar, context);
        sv9Var.setBackground(new hx9(d7c.u0(d7c.X5, z6cVar)));
        return sv9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
