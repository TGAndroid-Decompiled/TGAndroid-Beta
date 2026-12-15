package defpackage;

import android.view.View;
import android.view.WindowInsets;
public abstract class krc {
    public static ndd a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        ndd h = ndd.h(null, rootWindowInsets);
        kdd kddVar = h.a;
        kddVar.r(h);
        kddVar.d(view.getRootView());
        return h;
    }

    public static void b(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
