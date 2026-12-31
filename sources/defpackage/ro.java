package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class ro implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;

    public ro(Object obj, int i, int i2, byte b) {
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
                wo woVar = (wo) obj;
                woVar.getClass();
                woVar.u(en2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                woVar.invalidateSelf();
                return;
            case 1:
                int U0 = pm.U0(valueAnimator.getAnimatedFraction(), 1.0f, i2, i);
                d79 d79Var = ((vf5) obj).f;
                d79Var.setColorFilter(new PorterDuffColorFilter(U0, PorterDuff.Mode.SRC_IN));
                ave.G1(d79Var.getDrawable(), U0 & 620756991, true);
                return;
            case 2:
                j26 j26Var = (j26) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j26Var.p1.a = en2.f(floatValue, i2, i);
                j26Var.G0.invalidate();
                return;
            case 3:
                g38 g38Var = (g38) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g38Var.g1.a = en2.f(floatValue2, i2, i);
                g38Var.x0.invalidate();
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
                l7b l7bVar = (l7b) ((sh8) obj).b;
                l7bVar.l1.setAlpha(animatedFraction);
                l7bVar.p1.setAlpha(animatedFraction);
                if (i2 != 0) {
                    int i4 = (int) ((1.0f - animatedFraction) * i2);
                    l7bVar.M0(i + i4);
                    l7bVar.l1.setTranslationY(i4);
                    return;
                }
                return;
        }
    }
}
