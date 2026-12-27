package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class cp implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;

    public cp(Object obj, int i, int i2, byte b) {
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
                hp hpVar = (hp) obj;
                hpVar.getClass();
                hpVar.u(gr2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                hpVar.invalidateSelf();
                return;
            case 1:
                int U0 = an.U0(valueAnimator.getAnimatedFraction(), 1.0f, i2, i);
                tj9 tj9Var = ((do5) obj).f;
                tj9Var.setColorFilter(new PorterDuffColorFilter(U0, PorterDuff.Mode.SRC_IN));
                ord.G1(tj9Var.getDrawable(), U0 & 620756991, true);
                return;
            case 2:
                rb6 rb6Var = (rb6) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rb6Var.p1.a = gr2.f(floatValue, i2, i);
                rb6Var.G0.invalidate();
                return;
            case 3:
                sd8 sd8Var = (sd8) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sd8Var.g1.a = gr2.f(floatValue2, i2, i);
                sd8Var.x0.invalidate();
                return;
            case 4:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i3 = ScrollSlidingTextTabStrip.t0;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                scrollSlidingTextTabStrip.d0 = i2 * floatValue3;
                scrollSlidingTextTabStrip.e0 = i * floatValue3;
                scrollSlidingTextTabStrip.a.invalidate();
                scrollSlidingTextTabStrip.invalidate();
                return;
            default:
                float animatedFraction = valueAnimator.getAnimatedFraction();
                bob bobVar = (bob) ((ft8) obj).b;
                bobVar.l1.setAlpha(animatedFraction);
                bobVar.p1.setAlpha(animatedFraction);
                if (i2 != 0) {
                    int i4 = (int) ((1.0f - animatedFraction) * i2);
                    bobVar.M0(i + i4);
                    bobVar.l1.setTranslationY(i4);
                    return;
                }
                return;
        }
    }
}
