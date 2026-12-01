package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;
public final class cmc implements View.OnApplyWindowInsetsListener {
    public e8d a = null;
    public final View b;
    public final uv7 c;

    public cmc(View view, uv7 uv7Var) {
        this.b = view;
        this.c = uv7Var;
    }

    @Override
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        e8d h = e8d.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        uv7 uv7Var = this.c;
        if (i < 30) {
            dmc.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return uv7Var.q0(view, h).g();
            }
        }
        this.a = h;
        e8d q0 = uv7Var.q0(view, h);
        if (i >= 30) {
            return q0.g();
        }
        WeakHashMap weakHashMap = lmc.a;
        bmc.c(view);
        return q0.g();
    }
}
