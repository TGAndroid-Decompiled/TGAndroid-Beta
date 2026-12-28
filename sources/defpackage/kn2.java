package defpackage;

import android.content.Context;
import android.view.View;
public final class kn2 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        view.requestLayout();
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        ln2 ln2Var = new ln2(context, wieVar, (byte) 0);
        ln2Var.setIsSingleCell(true);
        ln2Var.setViewType(35);
        return ln2Var;
    }

    @Override
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        if (d3fVar.d == d3fVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
