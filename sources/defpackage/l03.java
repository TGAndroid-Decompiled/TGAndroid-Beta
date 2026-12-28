package defpackage;

import android.content.Context;
import android.view.View;
public final class l03 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        yaa yaaVar = (yaa) view;
        yaaVar.w = (t8d) d3fVar.H;
        yaaVar.f();
        yaaVar.setDivider(z);
        yaaVar.c(d3fVar.e, false);
    }

    @Override
    public final boolean c(d3f d3fVar, d3f d3fVar2) {
        return d3fVar.K(d3fVar2);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        yaa yaaVar = new yaa(context, wieVar);
        yaaVar.setBackground(null);
        return yaaVar;
    }

    @Override
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        return d3fVar.L(d3fVar2);
    }
}
