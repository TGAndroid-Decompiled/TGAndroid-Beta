package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
public final class kza extends dc6 {
    public final o4d r;

    public kza(o4d o4dVar, Context context) {
        super(context);
        this.r = o4dVar;
    }

    @Override
    public final void g(View view, xi9 xi9Var) {
        za zaVar = this.r.a;
        if (zaVar != null) {
            ni9 layoutManager = zaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, ni9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                xi9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
