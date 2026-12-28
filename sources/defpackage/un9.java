package defpackage;

import android.content.Context;
import android.view.View;
public final class un9 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        vn9 vn9Var = (vn9) view;
        nm0 nm0Var = (nm0) d3fVar.H;
        vn9Var.a = nm0Var;
        vn9Var.w = (mp9) d3fVar.I;
        vn9Var.x = ki6.a0;
        vn9Var.c(nm0Var);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new vn9(context, wieVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
