package defpackage;

import android.view.View;
import android.view.WindowInsets;
public abstract class alc {
    public static a7d a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        a7d h = a7d.h(null, rootWindowInsets);
        x6d x6dVar = h.a;
        x6dVar.r(h);
        x6dVar.d(view.getRootView());
        return h;
    }

    public static void b(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
