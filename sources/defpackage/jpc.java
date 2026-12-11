package defpackage;

import android.view.View;
import android.view.WindowInsets;
public abstract class jpc {
    public static kbd a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        kbd h = kbd.h(null, rootWindowInsets);
        hbd hbdVar = h.a;
        hbdVar.r(h);
        hbdVar.d(view.getRootView());
        return h;
    }

    public static void b(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
