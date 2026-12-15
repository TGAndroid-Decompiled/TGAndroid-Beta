package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
public final class gxa extends mb6 {
    public final v0d r;

    public gxa(v0d v0dVar, Context context) {
        super(context);
        this.r = v0dVar;
    }

    @Override
    public final void g(View view, wg9 wg9Var) {
        za zaVar = this.r.a;
        if (zaVar != null) {
            mg9 layoutManager = zaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, mg9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                wg9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
