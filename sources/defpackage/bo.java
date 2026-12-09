package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class bo implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;

    public bo(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                ho hoVar = (ho) obj;
                hoVar.getClass();
                hoVar.u(vo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                hoVar.invalidateSelf();
                return;
            case 1:
                int T0 = bm.T0(valueAnimator.getAnimatedFraction(), 1.0f, i2, i);
                la9 la9Var = ((mh5) obj).f;
                la9Var.setColorFilter(new PorterDuffColorFilter(T0, PorterDuff.Mode.SRC_IN));
                nwb.H1(la9Var.getDrawable(), T0 & 620756991, true);
                return;
            case 2:
                o46 o46Var = (o46) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o46Var.k1.a = vo2.f(floatValue, i2, i);
                o46Var.C0.invalidate();
                return;
            case 3:
                y48 y48Var = (y48) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y48Var.a1.a = vo2.f(floatValue2, i2, i);
                y48Var.t0.invalidate();
                return;
            case 4:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i3 = ScrollSlidingTextTabStrip.p0;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                scrollSlidingTextTabStrip.a0 = i2 * floatValue3;
                scrollSlidingTextTabStrip.b0 = i * floatValue3;
                scrollSlidingTextTabStrip.a.invalidate();
                scrollSlidingTextTabStrip.invalidate();
                return;
            default:
                float animatedFraction = valueAnimator.getAnimatedFraction();
                fdb fdbVar = (fdb) ((ik8) obj).b;
                fdbVar.i1.setAlpha(animatedFraction);
                fdbVar.m1.setAlpha(animatedFraction);
                if (i2 != 0) {
                    int i4 = (int) ((1.0f - animatedFraction) * i2);
                    fdbVar.L0(i + i4);
                    fdbVar.i1.setTranslationY(i4);
                    return;
                }
                return;
        }
    }
}
