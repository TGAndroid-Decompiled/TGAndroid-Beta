package defpackage;

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;
public final class n8d extends o8d {
    public final WindowInsetsAnimation e;

    public n8d(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static fu5 e(WindowInsetsAnimation.Bounds bounds) {
        return fu5.c(bounds.getUpperBound());
    }

    public static fu5 f(WindowInsetsAnimation.Bounds bounds) {
        return fu5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, c8d c8dVar) {
        frameLayout.setWindowInsetsAnimationCallback(new m8d(c8dVar));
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
