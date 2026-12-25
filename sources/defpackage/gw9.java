package defpackage;

import android.content.Context;
import android.view.View;
public final class gw9 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        hw9 hw9Var = (hw9) view;
        mn0 mn0Var = (mn0) yrcVar.H;
        hw9Var.a = mn0Var;
        hw9Var.w = (zx9) yrcVar.I;
        hw9Var.x = uo6.a0;
        hw9Var.c(mn0Var);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new hw9(context, z6cVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
