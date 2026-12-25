package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
public final class f6b extends ci6 {
    public final tcd r;

    public f6b(tcd tcdVar, Context context) {
        super(context);
        this.r = tcdVar;
    }

    @Override
    public final void g(View view, qo9 qo9Var) {
        za zaVar = this.r.a;
        if (zaVar != null) {
            go9 layoutManager = zaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, go9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                qo9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
