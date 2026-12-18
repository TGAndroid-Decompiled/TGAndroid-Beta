package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;
public final class t1d implements View.OnApplyWindowInsetsListener {
    public cod a = null;
    public final View b;
    public final i68 c;

    public t1d(View view, i68 i68Var) {
        this.b = view;
        this.c = i68Var;
    }

    @Override
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        cod h = cod.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        i68 i68Var = this.c;
        if (i < 30) {
            u1d.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return i68Var.J0(view, h).g();
            }
        }
        this.a = h;
        cod J0 = i68Var.J0(view, h);
        if (i >= 30) {
            return J0.g();
        }
        WeakHashMap weakHashMap = c2d.a;
        s1d.c(view);
        return J0.g();
    }
}
