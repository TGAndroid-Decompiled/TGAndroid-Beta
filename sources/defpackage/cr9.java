package defpackage;

import android.content.Context;
import android.view.View;
public final class cr9 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        ((dr9) view).g((nm0) d3fVar.H, (br9) d3fVar.I);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new dr9(i, wieVar, context);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
