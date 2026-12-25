package defpackage;

import android.view.View;
import android.view.WindowInsets;
public class dpd extends cpd {
    public static final ipd r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = ipd.h(null, windowInsets);
    }

    public dpd(ipd ipdVar, WindowInsets windowInsets) {
        super(ipdVar, windowInsets);
    }

    @Override
    public x26 f(int i) {
        return x26.c(this.c.getInsets(gpd.a(i)));
    }

    @Override
    public x26 g(int i) {
        return x26.c(this.c.getInsetsIgnoringVisibility(gpd.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(gpd.a(i));
    }

    @Override
    public final void d(View view) {
    }
}
