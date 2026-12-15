package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
public final class kxa extends pb6 {
    public final g1d r;

    public kxa(g1d g1dVar, Context context) {
        super(context);
        this.r = g1dVar;
    }

    @Override
    public final void g(View view, ah9 ah9Var) {
        za zaVar = this.r.a;
        if (zaVar != null) {
            qg9 layoutManager = zaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, qg9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                ah9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
