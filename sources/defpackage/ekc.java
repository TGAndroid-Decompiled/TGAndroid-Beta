package defpackage;

import android.view.View;
import android.view.WindowInsets;
public abstract class ekc {
    public static t5d a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        t5d h = t5d.h(null, rootWindowInsets);
        q5d q5dVar = h.a;
        q5dVar.r(h);
        q5dVar.d(view.getRootView());
        return h;
    }

    public static void b(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
