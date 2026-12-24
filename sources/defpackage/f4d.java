package defpackage;

import android.view.View;
import android.view.WindowInsets;
public abstract class f4d {
    public static rqd a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        rqd h = rqd.h(null, rootWindowInsets);
        oqd oqdVar = h.a;
        oqdVar.r(h);
        oqdVar.d(view.getRootView());
        return h;
    }

    public static void b(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
