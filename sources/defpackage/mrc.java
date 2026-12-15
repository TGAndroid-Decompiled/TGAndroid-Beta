package defpackage;

import android.view.View;
import android.view.WindowInsets;
public abstract class mrc {
    public static pdd a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        pdd h = pdd.h(null, rootWindowInsets);
        mdd mddVar = h.a;
        mddVar.r(h);
        mddVar.d(view.getRootView());
        return h;
    }

    public static void b(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
