package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
public final class e7b extends ei6 {
    public final eed r;

    public e7b(eed eedVar, Context context) {
        super(context);
        this.r = eedVar;
    }

    @Override
    public final void g(View view, qp9 qp9Var) {
        za zaVar = this.r.a;
        if (zaVar != null) {
            gp9 layoutManager = zaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, gp9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                qp9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
