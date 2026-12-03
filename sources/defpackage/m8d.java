package defpackage;

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;
public final class m8d extends n8d {
    public final WindowInsetsAnimation e;

    public m8d(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static eu5 e(WindowInsetsAnimation.Bounds bounds) {
        return eu5.c(bounds.getUpperBound());
    }

    public static eu5 f(WindowInsetsAnimation.Bounds bounds) {
        return eu5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, b8d b8dVar) {
        frameLayout.setWindowInsetsAnimationCallback(new l8d(b8dVar));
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
