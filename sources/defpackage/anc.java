package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;
public final class anc implements View.OnApplyWindowInsetsListener {
    public d9d a = null;
    public final View b;
    public final kw7 c;

    public anc(View view, kw7 kw7Var) {
        this.b = view;
        this.c = kw7Var;
    }

    @Override
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        d9d h = d9d.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        kw7 kw7Var = this.c;
        if (i < 30) {
            bnc.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return kw7Var.p0(view, h).g();
            }
        }
        this.a = h;
        d9d p0 = kw7Var.p0(view, h);
        if (i >= 30) {
            return p0.g();
        }
        WeakHashMap weakHashMap = jnc.a;
        zmc.c(view);
        return p0.g();
    }
}
