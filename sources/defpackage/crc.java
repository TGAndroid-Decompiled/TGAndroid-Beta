package defpackage;

import android.view.View;
import android.view.WindowInsets;
public abstract class crc {
    public static edd a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        edd h = edd.h(null, rootWindowInsets);
        bdd bddVar = h.a;
        bddVar.r(h);
        bddVar.d(view.getRootView());
        return h;
    }

    public static void b(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
