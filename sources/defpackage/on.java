package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class on implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;

    public on(Object obj, int i, int i2, byte b) {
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
                tn tnVar = (tn) obj;
                tnVar.getClass();
                tnVar.u(lo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                tnVar.invalidateSelf();
                return;
            case 1:
                int S0 = ol.S0(valueAnimator.getAnimatedFraction(), 1.0f, i2, i);
                n79 n79Var = ((tf5) obj).f;
                n79Var.setColorFilter(new PorterDuffColorFilter(S0, PorterDuff.Mode.SRC_IN));
                wtb.F1(n79Var.getDrawable(), S0 & 620756991, true);
                return;
            case 2:
                s26 s26Var = (s26) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s26Var.E1.a = lo2.f(floatValue, i2, i);
                s26Var.W0.invalidate();
                return;
            case 3:
                b28 b28Var = (b28) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b28Var.u1.a = lo2.f(floatValue2, i2, i);
                b28Var.N0.invalidate();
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
                mab mabVar = (mab) ((nh8) obj).b;
                mabVar.i1.setAlpha(animatedFraction);
                mabVar.m1.setAlpha(animatedFraction);
                if (i2 != 0) {
                    int i4 = (int) ((1.0f - animatedFraction) * i2);
                    mabVar.L0(i + i4);
                    mabVar.i1.setTranslationY(i4);
                    return;
                }
                return;
        }
    }
}
