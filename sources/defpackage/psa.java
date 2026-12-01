package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
public final class psa extends b86 {
    public final vvc r;

    public psa(vvc vvcVar, Context context) {
        super(context);
        this.r = vvcVar;
    }

    @Override
    public final void g(View view, qc9 qc9Var) {
        va vaVar = this.r.a;
        if (vaVar != null) {
            gc9 layoutManager = vaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, gc9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                qc9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
