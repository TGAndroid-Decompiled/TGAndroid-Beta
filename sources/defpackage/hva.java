package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
public final class hva extends m96 {
    public final syc r;

    public hva(syc sycVar, Context context) {
        super(context);
        this.r = sycVar;
    }

    @Override
    public final void g(View view, ze9 ze9Var) {
        ya yaVar = this.r.a;
        if (yaVar != null) {
            pe9 layoutManager = yaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, pe9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                ze9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
