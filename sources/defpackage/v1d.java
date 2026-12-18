package defpackage;

import android.view.View;
import android.view.WindowInsets;
public abstract class v1d {
    public static cod a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        cod h = cod.h(null, rootWindowInsets);
        znd zndVar = h.a;
        zndVar.r(h);
        zndVar.d(view.getRootView());
        return h;
    }

    public static void b(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
