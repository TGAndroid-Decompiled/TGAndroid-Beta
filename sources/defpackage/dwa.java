package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
public final class dwa extends sa6 {
    public final kzc r;

    public dwa(kzc kzcVar, Context context) {
        super(context);
        this.r = kzcVar;
    }

    @Override
    public final void g(View view, dg9 dg9Var) {
        za zaVar = this.r.a;
        if (zaVar != null) {
            tf9 layoutManager = zaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, tf9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                dg9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
