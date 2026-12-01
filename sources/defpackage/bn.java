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
                gnVar.u(yn2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                gnVar.invalidateSelf();
                return;
            case 1:
                int S0 = gl.S0(valueAnimator.getAnimatedFraction(), 1.0f, i2, i);
                u69 u69Var = ((af5) obj).f;
                u69Var.setColorFilter(new PorterDuffColorFilter(S0, PorterDuff.Mode.SRC_IN));
                ctb.F1(u69Var.getDrawable(), S0 & 620756991, true);
                return;
            case 2:
                z16 z16Var = (z16) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z16Var.A1.a = yn2.f(floatValue, i2, i);
                z16Var.S0.invalidate();
                return;
            case 3:
                l18 l18Var = (l18) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l18Var.q1.a = yn2.f(floatValue2, i2, i);
                l18Var.J0.invalidate();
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
                t9b t9bVar = (t9b) ((xg8) obj).b;
                t9bVar.i1.setAlpha(animatedFraction);
                t9bVar.m1.setAlpha(animatedFraction);
                if (i2 != 0) {
                    int i4 = (int) ((1.0f - animatedFraction) * i2);
                    t9bVar.L0(i + i4);
                    t9bVar.i1.setTranslationY(i4);
                    return;
                }
                return;
        }
    }
}
