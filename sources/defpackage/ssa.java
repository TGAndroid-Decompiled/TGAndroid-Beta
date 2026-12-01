package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
public final class ssa extends c86 {
    public final yvc r;

    public ssa(yvc yvcVar, Context context) {
        super(context);
        this.r = yvcVar;
    }

    @Override
    public final void g(View view, tc9 tc9Var) {
        va vaVar = this.r.a;
        if (vaVar != null) {
            jc9 layoutManager = vaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, jc9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                tc9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
