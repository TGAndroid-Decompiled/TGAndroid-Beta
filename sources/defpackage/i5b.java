package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
public final class i5b extends vg6 {
    public final rbd r;

    public i5b(rbd rbdVar, Context context) {
        super(context);
        this.r = rbdVar;
    }

    @Override
    public final void g(View view, xn9 xn9Var) {
        za zaVar = this.r.a;
        if (zaVar != null) {
            nn9 layoutManager = zaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, nn9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                xn9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
