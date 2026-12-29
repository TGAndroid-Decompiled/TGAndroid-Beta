package defpackage;

import android.content.Context;
import android.view.View;
public final class hq2 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        long j = v6fVar.C;
        ((iq2) view).a((int) j, (int) (j >>> 32), v6fVar.k, v6fVar.m, v6fVar.o, v6fVar.r);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new iq2(uleVar, context, false);
    }
}
