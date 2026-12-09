package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;
public final class rpc implements View.OnApplyWindowInsetsListener {
    public sbd a = null;
    public final View b;
    public final gz7 c;

    public rpc(View view, gz7 gz7Var) {
        this.b = view;
        this.c = gz7Var;
    }

    @Override
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        sbd h = sbd.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        gz7 gz7Var = this.c;
        if (i < 30) {
            spc.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return gz7Var.f0(view, h).g();
            }
        }
        this.a = h;
        sbd f0 = gz7Var.f0(view, h);
        if (i >= 30) {
            return f0.g();
        }
        WeakHashMap weakHashMap = aqc.a;
        qpc.c(view);
        return f0.g();
    }
}
