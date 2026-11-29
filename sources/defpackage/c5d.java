package defpackage;

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;
public final class c5d extends d5d {
    public final WindowInsetsAnimation e;

    public c5d(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static gs5 e(WindowInsetsAnimation.Bounds bounds) {
        return gs5.c(bounds.getUpperBound());
    }

    public static gs5 f(WindowInsetsAnimation.Bounds bounds) {
        return gs5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, r4d r4dVar) {
        frameLayout.setWindowInsetsAnimationCallback(new b5d(r4dVar));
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
