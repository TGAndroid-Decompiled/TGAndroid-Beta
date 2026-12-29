package defpackage;

import android.content.Context;
import android.view.View;
public final class vs9 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        ((ws9) view).g((nm0) v6fVar.H, (us9) v6fVar.I);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new ws9(i, uleVar, context);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
