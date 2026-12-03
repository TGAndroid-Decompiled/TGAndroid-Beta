package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
public final class lta extends v86 {
    public final twc r;

    public lta(twc twcVar, Context context) {
        super(context);
        this.r = twcVar;
    }

    @Override
    public final void g(View view, jd9 jd9Var) {
        wa waVar = this.r.a;
        if (waVar != null) {
            zc9 layoutManager = waVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, zc9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                jd9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
