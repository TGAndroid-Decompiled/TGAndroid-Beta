package defpackage;

import android.view.View;
import android.view.WindowInsets;
public abstract class imc {
    public static f8d a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        f8d h = f8d.h(null, rootWindowInsets);
        c8d c8dVar = h.a;
        c8dVar.r(h);
        c8dVar.d(view.getRootView());
        return h;
    }

    public static void b(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
