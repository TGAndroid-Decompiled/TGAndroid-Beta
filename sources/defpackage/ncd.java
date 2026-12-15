package defpackage;

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;
public final class ncd extends ocd {
    public final WindowInsetsAnimation e;

    public ncd(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static sw5 e(WindowInsetsAnimation.Bounds bounds) {
        return sw5.c(bounds.getUpperBound());
    }

    public static sw5 f(WindowInsetsAnimation.Bounds bounds) {
        return sw5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, ccd ccdVar) {
        frameLayout.setWindowInsetsAnimationCallback(new mcd(ccdVar));
    }

    @Override
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
