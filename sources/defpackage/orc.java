package defpackage;

import android.view.View;
import android.view.WindowInsets;
public abstract class orc {
    public static rdd a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        rdd h = rdd.h(null, rootWindowInsets);
        odd oddVar = h.a;
        oddVar.r(h);
        oddVar.d(view.getRootView());
        return h;
    }

    public static void b(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
