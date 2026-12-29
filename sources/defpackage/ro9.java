package defpackage;

import android.content.Context;
import android.view.View;
public final class ro9 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        ((so9) view).i((nm0) v6fVar.H, (zr9) v6fVar.I);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        so9 so9Var = new so9(i, uleVar, context);
        so9Var.setBackground(new nq9(yle.u0(yle.X5, uleVar)));
        return so9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
