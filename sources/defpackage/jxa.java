package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
public final class jxa extends ob6 {
    public final e1d r;

    public jxa(e1d e1dVar, Context context) {
        super(context);
        this.r = e1dVar;
    }

    @Override
    public final void g(View view, zg9 zg9Var) {
        za zaVar = this.r.a;
        if (zaVar != null) {
            pg9 layoutManager = zaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, pg9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                zg9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
