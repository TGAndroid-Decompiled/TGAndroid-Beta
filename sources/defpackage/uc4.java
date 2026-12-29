package defpackage;

import android.content.Context;
import android.view.View;
public final class uc4 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        vc4 vc4Var = (vc4) view;
        vc4Var.a((juc) v6fVar.H, z, v6fVar.u, false);
        vc4Var.f.a(v6fVar.u, false);
        vc4Var.setAddOnClickListener(v6fVar.E);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new vc4(context, uleVar);
    }
}
