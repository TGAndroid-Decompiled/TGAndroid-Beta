package defpackage;

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;
public final class j6d extends k6d {
    public final WindowInsetsAnimation e;

    public j6d(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static os5 e(WindowInsetsAnimation.Bounds bounds) {
        return os5.c(bounds.getUpperBound());
    }

    public static os5 f(WindowInsetsAnimation.Bounds bounds) {
        return os5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, y5d y5dVar) {
        frameLayout.setWindowInsetsAnimationCallback(new i6d(y5dVar));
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
