package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class co implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;

    public co(Object obj, int i, int i2, byte b) {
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
                io ioVar = (io) obj;
                ioVar.getClass();
                ioVar.u(hp2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                ioVar.invalidateSelf();
                return;
            case 1:
                int T0 = bm.T0(valueAnimator.getAnimatedFraction(), 1.0f, i2, i);
                gb9 gb9Var = ((ji5) obj).f;
                gb9Var.setColorFilter(new PorterDuffColorFilter(T0, PorterDuff.Mode.SRC_IN));
                cyb.F1(gb9Var.getDrawable(), T0 & 620756991, true);
                return;
            case 2:
                j56 j56Var = (j56) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j56Var.l1.a = hp2.f(floatValue, i2, i);
                j56Var.D0.invalidate();
                return;
            case 3:
                r58 r58Var = (r58) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r58Var.b1.a = hp2.f(floatValue2, i2, i);
                r58Var.u0.invalidate();
                return;
            case 4:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i3 = ScrollSlidingTextTabStrip.q0;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                scrollSlidingTextTabStrip.a0 = i2 * floatValue3;
                scrollSlidingTextTabStrip.b0 = i * floatValue3;
                scrollSlidingTextTabStrip.a.invalidate();
                scrollSlidingTextTabStrip.invalidate();
                return;
            default:
                float animatedFraction = valueAnimator.getAnimatedFraction();
                peb pebVar = (peb) ((cl8) obj).b;
                pebVar.i1.setAlpha(animatedFraction);
                pebVar.m1.setAlpha(animatedFraction);
                if (i2 != 0) {
                    int i4 = (int) ((1.0f - animatedFraction) * i2);
                    pebVar.L0(i + i4);
                    pebVar.i1.setTranslationY(i4);
                    return;
                }
                return;
        }
    }
}
