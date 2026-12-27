package defpackage;

import android.view.View;
import android.view.WindowInsets;
public class r9f extends q9f {
    public static final w9f r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = w9f.h(null, windowInsets);
    }

    public r9f(w9f w9fVar, WindowInsets windowInsets) {
        super(w9fVar, windowInsets);
    }

    @Override
    public t26 f(int i) {
        return t26.c(this.c.getInsets(u9f.a(i)));
    }

    @Override
    public t26 g(int i) {
        return t26.c(this.c.getInsetsIgnoringVisibility(u9f.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(u9f.a(i));
    }

    @Override
    public final void d(View view) {
    }
}
