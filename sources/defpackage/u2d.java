package defpackage;

import android.view.View;
import android.view.WindowInsets;
public abstract class u2d {
    public static ipd a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        ipd h = ipd.h(null, rootWindowInsets);
        fpd fpdVar = h.a;
        fpdVar.r(h);
        fpdVar.d(view.getRootView());
        return h;
    }

    public static void b(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
