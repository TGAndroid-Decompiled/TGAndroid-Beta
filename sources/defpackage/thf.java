package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;
public final class thf implements View.OnApplyWindowInsetsListener {
    public b4g a = null;
    public final View b;
    public final t18 c;

    public thf(View view, t18 t18Var) {
        this.b = view;
        this.c = t18Var;
    }

    @Override
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        b4g h = b4g.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        t18 t18Var = this.c;
        if (i < 30) {
            uhf.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return t18Var.w1(view, h).g();
            }
        }
        this.a = h;
        b4g w1 = t18Var.w1(view, h);
        if (i >= 30) {
            return w1.g();
        }
        WeakHashMap weakHashMap = cif.a;
        shf.c(view);
        return w1.g();
    }
}
