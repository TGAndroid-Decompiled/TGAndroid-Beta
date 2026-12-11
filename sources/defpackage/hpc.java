package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;
public final class hpc implements View.OnApplyWindowInsetsListener {
    public kbd a = null;
    public final View b;
    public final ty7 c;

    public hpc(View view, ty7 ty7Var) {
        this.b = view;
        this.c = ty7Var;
    }

    @Override
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        kbd h = kbd.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        ty7 ty7Var = this.c;
        if (i < 30) {
            ipc.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return ty7Var.F0(view, h).g();
            }
        }
        this.a = h;
        kbd F0 = ty7Var.F0(view, h);
        if (i >= 30) {
            return F0.g();
        }
        WeakHashMap weakHashMap = qpc.a;
        gpc.c(view);
        return F0.g();
    }
}
