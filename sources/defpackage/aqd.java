package defpackage;

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;
public final class aqd extends bqd {
    public final WindowInsetsAnimation e;

    public aqd(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static b36 e(WindowInsetsAnimation.Bounds bounds) {
        return b36.c(bounds.getUpperBound());
    }

    public static b36 f(WindowInsetsAnimation.Bounds bounds) {
        return b36.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, ppd ppdVar) {
        frameLayout.setWindowInsetsAnimationCallback(new zpd(ppdVar));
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
