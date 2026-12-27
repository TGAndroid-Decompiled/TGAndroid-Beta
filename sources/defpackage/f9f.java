package defpackage;

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;
public final class f9f extends g9f {
    public final WindowInsetsAnimation e;

    public f9f(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static t26 e(WindowInsetsAnimation.Bounds bounds) {
        return t26.c(bounds.getUpperBound());
    }

    public static t26 f(WindowInsetsAnimation.Bounds bounds) {
        return t26.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, u8f u8fVar) {
        frameLayout.setWindowInsetsAnimationCallback(new e9f(u8fVar));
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
