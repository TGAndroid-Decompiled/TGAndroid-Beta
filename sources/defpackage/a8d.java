package defpackage;

import android.view.View;
import android.view.WindowInsets;
public class a8d extends z7d {
    public static final f8d r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = f8d.h(null, windowInsets);
    }

    public a8d(f8d f8dVar, WindowInsets windowInsets) {
        super(f8dVar, windowInsets);
    }

    @Override
    public kt5 f(int i) {
        return kt5.c(this.c.getInsets(d8d.a(i)));
    }

    @Override
    public kt5 g(int i) {
        return kt5.c(this.c.getInsetsIgnoringVisibility(d8d.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(d8d.a(i));
    }

    @Override
    public final void d(View view) {
    }
}
