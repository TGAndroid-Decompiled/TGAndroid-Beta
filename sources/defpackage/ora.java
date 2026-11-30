package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
public final class ora extends f76 {
    public final vuc r;

    public ora(vuc vucVar, Context context) {
        super(context);
        this.r = vucVar;
    }

    @Override
    public final void g(View view, pb9 pb9Var) {
        wa waVar = this.r.a;
        if (waVar != null) {
            fb9 layoutManager = waVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, fb9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                pb9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
