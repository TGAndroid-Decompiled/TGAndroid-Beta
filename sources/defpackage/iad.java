package defpackage;

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;
public final class iad extends jad {
    public final WindowInsetsAnimation e;

    public iad(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static uu5 e(WindowInsetsAnimation.Bounds bounds) {
        return uu5.c(bounds.getUpperBound());
    }

    public static uu5 f(WindowInsetsAnimation.Bounds bounds) {
        return uu5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, x9d x9dVar) {
        frameLayout.setWindowInsetsAnimationCallback(new had(x9dVar));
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
