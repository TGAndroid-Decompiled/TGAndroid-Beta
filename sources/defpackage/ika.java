package defpackage;

import android.content.Context;
import android.view.View;
public final class ika extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        Object obj = d3fVar.H;
        if (obj instanceof r09) {
            r09 r09Var = (r09) obj;
            ((kka) view).b(d3fVar.m, r09Var.d, r09Var.e, z);
        } else if (obj instanceof ui7) {
            ((kka) view).a(d3fVar.m, ((ui7) obj).b, true, z);
        }
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new kka(context);
    }
}
