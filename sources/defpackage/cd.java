package defpackage;

import android.content.Context;
import android.view.View;
public final class cd extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        dd ddVar = (dd) view;
        t7d t7dVar = (t7d) v6fVar.H;
        boolean z2 = v6fVar.e;
        boolean z3 = true;
        if (v6fVar.A != 1) {
            z3 = false;
        }
        ddVar.a(t7dVar, null, false, z2, z3, z);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new dd(i, uleVar, context);
    }
}
