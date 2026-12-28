package defpackage;

import android.content.Context;
import android.view.View;
public final class fn9 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        gn9 gn9Var = (gn9) view;
        nm0 nm0Var = (nm0) d3fVar.H;
        gn9Var.a = nm0Var;
        gn9Var.I = (en9) d3fVar.I;
        gn9Var.c(nm0Var);
        gn9Var.i();
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        gn9 gn9Var = new gn9(i, wieVar, context);
        gn9Var.setBackground(new uo9(aje.u0(aje.X5, wieVar)));
        return gn9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
