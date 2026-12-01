package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
public final class tsa extends b86 {
    public final zvc r;

    public tsa(zvc zvcVar, Context context) {
        super(context);
        this.r = zvcVar;
    }

    @Override
    public final void g(View view, uc9 uc9Var) {
        va vaVar = this.r.a;
        if (vaVar != null) {
            kc9 layoutManager = vaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, kc9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                uc9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
