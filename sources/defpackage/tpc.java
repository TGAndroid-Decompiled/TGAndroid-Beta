package defpackage;

import android.view.View;
import android.view.WindowInsets;
public abstract class tpc {
    public static sbd a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        sbd h = sbd.h(null, rootWindowInsets);
        pbd pbdVar = h.a;
        pbdVar.r(h);
        pbdVar.d(view.getRootView());
        return h;
    }

    public static void b(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
