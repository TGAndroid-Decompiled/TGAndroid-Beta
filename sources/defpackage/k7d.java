package defpackage;

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;
public final class k7d extends l7d {
    public final WindowInsetsAnimation e;

    public k7d(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static kt5 e(WindowInsetsAnimation.Bounds bounds) {
        return kt5.c(bounds.getUpperBound());
    }

    public static kt5 f(WindowInsetsAnimation.Bounds bounds) {
        return kt5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, z6d z6dVar) {
        frameLayout.setWindowInsetsAnimationCallback(new j7d(z6dVar));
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
