package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
public final class mta extends w86 {
    public final uwc r;

    public mta(uwc uwcVar, Context context) {
        super(context);
        this.r = uwcVar;
    }

    @Override
    public final void g(View view, kd9 kd9Var) {
        wa waVar = this.r.a;
        if (waVar != null) {
            ad9 layoutManager = waVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, ad9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                kd9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
