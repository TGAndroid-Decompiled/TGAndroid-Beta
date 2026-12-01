package defpackage;

import android.view.View;
import android.view.WindowInsets;
public abstract class bmc {
    public static b8d a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        b8d h = b8d.h(null, rootWindowInsets);
        y7d y7dVar = h.a;
        y7dVar.r(h);
        y7dVar.d(view.getRootView());
        return h;
    }

    public static void b(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
