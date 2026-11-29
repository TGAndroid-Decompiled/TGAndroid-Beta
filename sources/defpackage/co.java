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
                ioVar.u(co2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                ioVar.invalidateSelf();
                return;
            case 1:
                int R0 = hm.R0(valueAnimator.getAnimatedFraction(), 1.0f, i2, i);
                t49 t49Var = ((td5) obj).f;
                t49Var.setColorFilter(new PorterDuffColorFilter(R0, PorterDuff.Mode.SRC_IN));
                brb.F1(t49Var.getDrawable(), R0 & 620756991, true);
                return;
            case 2:
                t06 t06Var = (t06) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t06Var.A1.a = co2.f(floatValue, i2, i);
                t06Var.S0.invalidate();
                return;
            case 3:
                mz7 mz7Var = (mz7) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mz7Var.q1.a = co2.f(floatValue2, i2, i);
                mz7Var.J0.invalidate();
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
                p7b p7bVar = (p7b) ((ve8) obj).b;
                p7bVar.m1.setAlpha(animatedFraction);
                p7bVar.q1.setAlpha(animatedFraction);
                if (i2 != 0) {
                    int i4 = (int) ((1.0f - animatedFraction) * i2);
                    p7bVar.R0(i + i4);
                    p7bVar.m1.setTranslationY(i4);
                    return;
                }
                return;
        }
    }
}
