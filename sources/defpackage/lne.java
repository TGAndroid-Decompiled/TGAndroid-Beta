package defpackage;

import android.view.View;
import android.view.WindowInsets;
public abstract class lne {
    public static w9f a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        w9f h = w9f.h(null, rootWindowInsets);
        t9f t9fVar = h.a;
        t9fVar.r(h);
        t9fVar.d(view.getRootView());
        return h;
    }

    public static void b(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
