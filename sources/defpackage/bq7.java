package defpackage;

import android.content.Context;
import android.view.View;
public final class bq7 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        cq7 cq7Var = (cq7) view;
        cq7Var.a(d3fVar.d, d3fVar.A, (kgb) d3fVar.H);
        cq7Var.b(d3fVar.e, false);
        boolean z2 = d3fVar.f;
        if (cq7Var.h != z2) {
            cq7Var.h = z2;
            cq7Var.J.a(z2);
            cq7Var.invalidate();
        }
        cq7Var.setOnCheckboxClick(d3fVar.E);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new cq7(context, wieVar);
    }
}
