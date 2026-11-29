package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
public final class pqa extends w66 {
    public final utc r;

    public pqa(utc utcVar, Context context) {
        super(context);
        this.r = utcVar;
    }

    @Override
    public final void g(View view, sa9 sa9Var) {
        wa waVar = this.r.a;
        if (waVar != null) {
            ia9 layoutManager = waVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, ia9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                sa9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
