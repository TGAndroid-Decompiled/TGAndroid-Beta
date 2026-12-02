package defpackage;

import android.view.View;
import android.view.WindowInsets;
public abstract class dnc {
    public static e9d a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        e9d h = e9d.h(null, rootWindowInsets);
        b9d b9dVar = h.a;
        b9dVar.r(h);
        b9dVar.d(view.getRootView());
        return h;
    }

    public static void b(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
