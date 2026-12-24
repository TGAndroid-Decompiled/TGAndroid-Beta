package defpackage;

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;
public final class kgd extends lgd {
    public final WindowInsetsAnimation e;

    public kgd(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static hx5 e(WindowInsetsAnimation.Bounds bounds) {
        return hx5.c(bounds.getUpperBound());
    }

    public static hx5 f(WindowInsetsAnimation.Bounds bounds) {
        return hx5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, yfd yfdVar) {
        frameLayout.setWindowInsetsAnimationCallback(new jgd(yfdVar));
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
