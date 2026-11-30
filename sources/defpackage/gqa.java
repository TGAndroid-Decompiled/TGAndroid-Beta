package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
public final class gqa extends b66 {
    public final ktc r;

    public gqa(ktc ktcVar, Context context) {
        super(context);
        this.r = ktcVar;
    }

    @Override
    public final void g(View view, ia9 ia9Var) {
        va vaVar = this.r.a;
        if (vaVar != null) {
            y99 layoutManager = vaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, y99.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                ia9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
