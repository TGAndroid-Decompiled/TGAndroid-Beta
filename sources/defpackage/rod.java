package defpackage;

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;
public final class rod extends sod {
    public final WindowInsetsAnimation e;

    public rod(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static x26 e(WindowInsetsAnimation.Bounds bounds) {
        return x26.c(bounds.getUpperBound());
    }

    public static x26 f(WindowInsetsAnimation.Bounds bounds) {
        return x26.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, fod fodVar) {
        frameLayout.setWindowInsetsAnimationCallback(new qod(fodVar));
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
