package defpackage;

import android.content.Context;
import android.view.View;
public final class lp9 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        ((mp9) view).c = (nm0) v6fVar.H;
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new mp9(context, uleVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
