package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;
public final class ckc implements View.OnApplyWindowInsetsListener {
    public t5d a = null;
    public final View b;
    public final st7 c;

    public ckc(View view, st7 st7Var) {
        this.b = view;
        this.c = st7Var;
    }

    @Override
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        t5d h = t5d.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        st7 st7Var = this.c;
        if (i < 30) {
            dkc.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return st7Var.R(view, h).g();
            }
        }
        this.a = h;
        t5d R = st7Var.R(view, h);
        if (i >= 30) {
            return R.g();
        }
        WeakHashMap weakHashMap = lkc.a;
        bkc.c(view);
        return R.g();
    }
}
