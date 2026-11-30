package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class bn implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;

    public bn(Object obj, int i, int i2, byte b) {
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
                gn gnVar = (gn) obj;
                gnVar.getClass();
                gnVar.u(en2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                gnVar.invalidateSelf();
                return;
            case 1:
                int S0 = gl.S0(valueAnimator.getAnimatedFraction(), 1.0f, i2, i);
                m49 m49Var = ((xc5) obj).f;
                m49Var.setColorFilter(new PorterDuffColorFilter(S0, PorterDuff.Mode.SRC_IN));
                pqb.F1(m49Var.getDrawable(), S0 & 620756991, true);
                return;
            case 2:
                yz5 yz5Var = (yz5) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yz5Var.u1.a = en2.f(floatValue, i2, i);
                yz5Var.M0.invalidate();
                return;
            case 3:
                az7 az7Var = (az7) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                az7Var.k1.a = en2.f(floatValue2, i2, i);
                az7Var.D0.invalidate();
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
                i7b i7bVar = (i7b) ((le8) obj).b;
                i7bVar.m1.setAlpha(animatedFraction);
                i7bVar.q1.setAlpha(animatedFraction);
                if (i2 != 0) {
                    int i4 = (int) ((1.0f - animatedFraction) * i2);
                    i7bVar.R0(i + i4);
                    i7bVar.m1.setTranslationY(i4);
                    return;
                }
                return;
        }
    }
}
