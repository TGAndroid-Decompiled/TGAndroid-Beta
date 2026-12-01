package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;
public final class gmc implements View.OnApplyWindowInsetsListener {
    public f8d a = null;
    public final View b;
    public final vv7 c;

    public gmc(View view, vv7 vv7Var) {
        this.b = view;
        this.c = vv7Var;
    }

    @Override
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        f8d h = f8d.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        vv7 vv7Var = this.c;
        if (i < 30) {
            hmc.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return vv7Var.q0(view, h).g();
            }
        }
        this.a = h;
        f8d q0 = vv7Var.q0(view, h);
        if (i >= 30) {
            return q0.g();
        }
        WeakHashMap weakHashMap = pmc.a;
        fmc.c(view);
        return q0.g();
    }
}
