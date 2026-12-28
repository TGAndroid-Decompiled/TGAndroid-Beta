package defpackage;

import android.content.Context;
import android.view.View;
public final class gq2 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        long j = d3fVar.C;
        ((hq2) view).a((int) j, (int) (j >>> 32), d3fVar.k, d3fVar.m, d3fVar.o, d3fVar.r);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new hq2(wieVar, context, false);
    }
}
