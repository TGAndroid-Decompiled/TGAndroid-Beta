package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;
public final class bnc implements View.OnApplyWindowInsetsListener {
    public e9d a = null;
    public final View b;
    public final lw7 c;

    public bnc(View view, lw7 lw7Var) {
        this.b = view;
        this.c = lw7Var;
    }

    @Override
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        e9d h = e9d.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        lw7 lw7Var = this.c;
        if (i < 30) {
            cnc.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return lw7Var.p0(view, h).g();
            }
        }
        this.a = h;
        e9d p0 = lw7Var.p0(view, h);
        if (i >= 30) {
            return p0.g();
        }
        WeakHashMap weakHashMap = knc.a;
        anc.c(view);
        return p0.g();
    }
}
