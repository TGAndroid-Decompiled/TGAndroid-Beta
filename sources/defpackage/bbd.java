package defpackage;

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;
public final class bbd extends cbd {
    public final WindowInsetsAnimation e;

    public bbd(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static yv5 e(WindowInsetsAnimation.Bounds bounds) {
        return yv5.c(bounds.getUpperBound());
    }

    public static yv5 f(WindowInsetsAnimation.Bounds bounds) {
        return yv5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, qad qadVar) {
        frameLayout.setWindowInsetsAnimationCallback(new abd(qadVar));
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
