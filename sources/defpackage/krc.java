package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;
public final class krc implements View.OnApplyWindowInsetsListener {
    public pdd a = null;
    public final View b;
    public final wz7 c;

    public krc(View view, wz7 wz7Var) {
        this.b = view;
        this.c = wz7Var;
    }

    @Override
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        pdd h = pdd.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        wz7 wz7Var = this.c;
        if (i < 30) {
            lrc.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return wz7Var.r1(view, h).g();
            }
        }
        this.a = h;
        pdd r1 = wz7Var.r1(view, h);
        if (i >= 30) {
            return r1.g();
        }
        WeakHashMap weakHashMap = trc.a;
        jrc.c(view);
        return r1.g();
    }
}
