package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;
public final class qjc implements View.OnApplyWindowInsetsListener {
    public i5d a = null;
    public final View b;
    public final it7 c;

    public qjc(View view, it7 it7Var) {
        this.b = view;
        this.c = it7Var;
    }

    @Override
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        i5d h = i5d.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        it7 it7Var = this.c;
        if (i < 30) {
            rjc.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return it7Var.S(view, h).g();
            }
        }
        this.a = h;
        i5d S = it7Var.S(view, h);
        if (i >= 30) {
            return S.g();
        }
        WeakHashMap weakHashMap = zjc.a;
        pjc.c(view);
        return S.g();
    }
}
