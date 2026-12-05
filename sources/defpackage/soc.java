package defpackage;

import android.view.View;
import android.view.WindowInsets;
public abstract class soc {
    public static tad a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        tad h = tad.h(null, rootWindowInsets);
        qad qadVar = h.a;
        qadVar.r(h);
        qadVar.d(view.getRootView());
        return h;
    }

    public static void b(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
