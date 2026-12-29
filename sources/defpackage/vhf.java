package defpackage;

import android.view.View;
import android.view.WindowInsets;
public abstract class vhf {
    public static b4g a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        b4g h = b4g.h(null, rootWindowInsets);
        y3g y3gVar = h.a;
        y3gVar.r(h);
        y3gVar.d(view.getRootView());
        return h;
    }

    public static void b(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
