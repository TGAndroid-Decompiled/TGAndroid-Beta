package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
public final class mxa extends rb6 {
    public final i1d r;

    public mxa(i1d i1dVar, Context context) {
        super(context);
        this.r = i1dVar;
    }

    @Override
    public final void g(View view, ch9 ch9Var) {
        za zaVar = this.r.a;
        if (zaVar != null) {
            sg9 layoutManager = zaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, sg9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                ch9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
