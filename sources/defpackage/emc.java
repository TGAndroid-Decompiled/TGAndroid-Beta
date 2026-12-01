package defpackage;

import android.view.View;
import android.view.WindowInsets;
public abstract class emc {
    public static e8d a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        e8d h = e8d.h(null, rootWindowInsets);
        b8d b8dVar = h.a;
        b8dVar.r(h);
        b8dVar.d(view.getRootView());
        return h;
    }

    public static void b(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
