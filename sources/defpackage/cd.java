package defpackage;

import android.content.Context;
import android.view.View;
public final class cd extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        dd ddVar = (dd) view;
        z4d z4dVar = (z4d) d3fVar.H;
        boolean z2 = d3fVar.e;
        boolean z3 = true;
        if (d3fVar.A != 1) {
            z3 = false;
        }
        ddVar.a(z4dVar, null, false, z2, z3, z);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new dd(i, wieVar, context);
    }
}
