package defpackage;

import android.content.Context;
import android.view.View;
public final class tc4 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        uc4 uc4Var = (uc4) view;
        uc4Var.a((rrc) d3fVar.H, z, d3fVar.u, false);
        uc4Var.f.a(d3fVar.u, false);
        uc4Var.setAddOnClickListener(d3fVar.E);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new uc4(context, wieVar);
    }
}
