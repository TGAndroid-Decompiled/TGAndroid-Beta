package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;
public final class tuc implements View.OnApplyWindowInsetsListener {
    public bhd a = null;
    public final View b;
    public final l18 c;

    public tuc(View view, l18 l18Var) {
        this.b = view;
        this.c = l18Var;
    }

    @Override
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        bhd h = bhd.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        l18 l18Var = this.c;
        if (i < 30) {
            uuc.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return l18Var.N1(view, h).g();
            }
        }
        this.a = h;
        bhd N1 = l18Var.N1(view, h);
        if (i >= 30) {
            return N1.g();
        }
        WeakHashMap weakHashMap = cvc.a;
        suc.c(view);
        return N1.g();
    }
}
