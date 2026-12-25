package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;
public final class s2d implements View.OnApplyWindowInsetsListener {
    public ipd a = null;
    public final View b;
    public final a78 c;

    public s2d(View view, a78 a78Var) {
        this.b = view;
        this.c = a78Var;
    }

    @Override
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        ipd h = ipd.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        a78 a78Var = this.c;
        if (i < 30) {
            t2d.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return a78Var.z1(view, h).g();
            }
        }
        this.a = h;
        ipd z1 = a78Var.z1(view, h);
        if (i >= 30) {
            return z1.g();
        }
        WeakHashMap weakHashMap = b3d.a;
        r2d.c(view);
        return z1.g();
    }
}
