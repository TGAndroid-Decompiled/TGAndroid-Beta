package defpackage;

import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;
public final class pzf extends qzf {
    public final WindowInsetsAnimation e;

    public pzf(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    public static dx5 e(WindowInsetsAnimation.Bounds bounds) {
        return dx5.c(bounds.getUpperBound());
    }

    public static dx5 f(WindowInsetsAnimation.Bounds bounds) {
        return dx5.c(bounds.getLowerBound());
    }

    public static void g(FrameLayout frameLayout, ezf ezfVar) {
        frameLayout.setWindowInsetsAnimationCallback(new ozf(ezfVar));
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
