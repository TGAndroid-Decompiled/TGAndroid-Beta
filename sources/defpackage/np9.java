package defpackage;

import android.content.Context;
import android.view.View;
public final class np9 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        op9 op9Var = (op9) view;
        nm0 nm0Var = (nm0) v6fVar.H;
        op9Var.a = nm0Var;
        op9Var.w = (fr9) v6fVar.I;
        op9Var.x = fj6.a0;
        op9Var.c(nm0Var);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new op9(context, uleVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
