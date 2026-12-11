package defpackage;

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;
public final class tad extends uad {
    public final WindowInsetsAnimation e;

    public tad(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static xv5 e(WindowInsetsAnimation.Bounds bounds) {
        return xv5.c(bounds.getUpperBound());
    }

    public static xv5 f(WindowInsetsAnimation.Bounds bounds) {
        return xv5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, iad iadVar) {
        frameLayout.setWindowInsetsAnimationCallback(new sad(iadVar));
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
