package defpackage;

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;
public final class cad extends dad {
    public final WindowInsetsAnimation e;

    public cad(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static nu5 e(WindowInsetsAnimation.Bounds bounds) {
        return nu5.c(bounds.getUpperBound());
    }

    public static nu5 f(WindowInsetsAnimation.Bounds bounds) {
        return nu5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, r9d r9dVar) {
        frameLayout.setWindowInsetsAnimationCallback(new bad(r9dVar));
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
