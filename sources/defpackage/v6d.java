package defpackage;

import android.view.View;
import android.view.WindowInsets;
public class v6d extends u6d {
    public static final a7d r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = a7d.h(null, windowInsets);
    }

    public v6d(a7d a7dVar, WindowInsets windowInsets) {
        super(a7dVar, windowInsets);
    }

    @Override
    public os5 f(int i) {
        return os5.c(this.c.getInsets(y6d.a(i)));
    }

    @Override
    public os5 g(int i) {
        return os5.c(this.c.getInsetsIgnoringVisibility(y6d.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(y6d.a(i));
    }

    @Override
    public final void d(View view) {
    }
}
