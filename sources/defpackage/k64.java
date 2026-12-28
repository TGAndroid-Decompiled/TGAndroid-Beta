package defpackage;

import android.content.Context;
import android.view.View;
public final class k64 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        l64 l64Var = (l64) view;
        l64Var.n = (d8f) d3fVar.H;
        l64Var.r = d3fVar;
        l64Var.b(d3fVar.A, false);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new l64(context, wieVar);
    }
}
