package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;
public final class irc implements View.OnApplyWindowInsetsListener {
    public ndd a = null;
    public final View b;
    public final vz7 c;

    public irc(View view, vz7 vz7Var) {
        this.b = view;
        this.c = vz7Var;
    }

    @Override
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        ndd h = ndd.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        vz7 vz7Var = this.c;
        if (i < 30) {
            jrc.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return vz7Var.r1(view, h).g();
            }
        }
        this.a = h;
        ndd r1 = vz7Var.r1(view, h);
        if (i >= 30) {
            return r1.g();
        }
        WeakHashMap weakHashMap = rrc.a;
        hrc.c(view);
        return r1.g();
    }
}
