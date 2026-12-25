package defpackage;

import android.view.WindowInsets;
public final class epd extends dpd {
    public static final ipd s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = ipd.h(null, windowInsets);
    }

    public epd(ipd ipdVar, WindowInsets windowInsets) {
        super(ipdVar, windowInsets);
    }

    @Override
    public x26 f(int i) {
        return x26.c(this.c.getInsets(hpd.a(i)));
    }

    @Override
    public x26 g(int i) {
        return x26.c(this.c.getInsetsIgnoringVisibility(hpd.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(hpd.a(i));
    }
}
