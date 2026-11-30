package defpackage;

import android.view.View;
import android.view.WindowInsets;
public abstract class sjc {
    public static i5d a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        i5d h = i5d.h(null, rootWindowInsets);
        f5d f5dVar = h.a;
        f5dVar.r(h);
        f5dVar.d(view.getRootView());
        return h;
    }

    public static void b(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
