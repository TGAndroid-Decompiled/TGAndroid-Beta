package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class cn implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;

    public cn(Object obj, int i, int i2, byte b) {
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
                hn hnVar = (hn) obj;
                hnVar.getClass();
                hnVar.u(fn2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                hnVar.invalidateSelf();
                return;
            case 1:
                int S0 = hl.S0(valueAnimator.getAnimatedFraction(), 1.0f, i2, i);
                s59 s59Var = ((be5) obj).f;
                s59Var.setColorFilter(new PorterDuffColorFilter(S0, PorterDuff.Mode.SRC_IN));
                xrb.F1(s59Var.getDrawable(), S0 & 620756991, true);
                return;
            case 2:
                b16 b16Var = (b16) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b16Var.A1.a = fn2.f(floatValue, i2, i);
                b16Var.S0.invalidate();
                return;
            case 3:
                h08 h08Var = (h08) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h08Var.q1.a = fn2.f(floatValue2, i2, i);
                h08Var.J0.invalidate();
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
                p8b p8bVar = (p8b) ((tf8) obj).b;
                p8bVar.m1.setAlpha(animatedFraction);
                p8bVar.q1.setAlpha(animatedFraction);
                if (i2 != 0) {
                    int i4 = (int) ((1.0f - animatedFraction) * i2);
                    p8bVar.R0(i + i4);
                    p8bVar.m1.setTranslationY(i4);
                    return;
                }
                return;
        }
    }
}
