package defpackage;

import android.content.Context;
import android.view.View;
public final class l64 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        m64 m64Var = (m64) view;
        m64Var.n = (ubf) v6fVar.H;
        m64Var.r = v6fVar;
        m64Var.b(v6fVar.A, false);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new m64(context, uleVar);
    }
}
