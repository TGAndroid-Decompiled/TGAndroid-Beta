package defpackage;

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;
public final class lnd extends mnd {
    public final WindowInsetsAnimation e;

    public lnd(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static u16 e(WindowInsetsAnimation.Bounds bounds) {
        return u16.c(bounds.getUpperBound());
    }

    public static u16 f(WindowInsetsAnimation.Bounds bounds) {
        return u16.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, and andVar) {
        frameLayout.setWindowInsetsAnimationCallback(new knd(andVar));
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
