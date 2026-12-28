package defpackage;

import android.content.Context;
import android.view.View;
public final class cg6 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        ((dg6) view).set((ig6) d3fVar.H);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        dg6 dg6Var = new dg6(i, context, false);
        dg6Var.setLayoutParams(new wf9(-2, -2));
        return dg6Var;
    }

    @Override
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        if (d3fVar.H == d3fVar2.H) {
            return true;
        }
        return false;
    }
}
