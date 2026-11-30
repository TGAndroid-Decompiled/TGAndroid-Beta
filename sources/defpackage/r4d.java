package defpackage;

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;
public final class r4d extends s4d {
    public final WindowInsetsAnimation e;

    public r4d(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static lr5 e(WindowInsetsAnimation.Bounds bounds) {
        return lr5.c(bounds.getUpperBound());
    }

    public static lr5 f(WindowInsetsAnimation.Bounds bounds) {
        return lr5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, g4d g4dVar) {
        frameLayout.setWindowInsetsAnimationCallback(new q4d(g4dVar));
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
