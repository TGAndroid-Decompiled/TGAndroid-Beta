package defpackage;

import android.view.View;
import android.view.WindowInsets;
public abstract class cnc {
    public static d9d a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        d9d h = d9d.h(null, rootWindowInsets);
        a9d a9dVar = h.a;
        a9dVar.r(h);
        a9dVar.d(view.getRootView());
        return h;
    }

    public static void b(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
