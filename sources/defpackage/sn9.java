package defpackage;

import android.content.Context;
import android.view.View;
public final class sn9 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        ((tn9) view).c = (nm0) d3fVar.H;
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new tn9(context, wieVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
