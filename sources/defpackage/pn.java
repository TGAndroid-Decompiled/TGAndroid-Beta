package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class pn implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;

    public pn(Object obj, int i, int i2, byte b) {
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
                un unVar = (un) obj;
                unVar.getClass();
                unVar.u(mo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                unVar.invalidateSelf();
                return;
            case 1:
                int S0 = pl.S0(valueAnimator.getAnimatedFraction(), 1.0f, i2, i);
                x89 x89Var = ((cg5) obj).f;
                x89Var.setColorFilter(new PorterDuffColorFilter(S0, PorterDuff.Mode.SRC_IN));
                lvb.F1(x89Var.getDrawable(), S0 & 620756991, true);
                return;
            case 2:
                d36 d36Var = (d36) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d36Var.E1.a = mo2.f(floatValue, i2, i);
                d36Var.W0.invalidate();
                return;
            case 3:
                j38 j38Var = (j38) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j38Var.u1.a = mo2.f(floatValue2, i2, i);
                j38Var.N0.invalidate();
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
                zbb zbbVar = (zbb) ((vi8) obj).b;
                zbbVar.i1.setAlpha(animatedFraction);
                zbbVar.m1.setAlpha(animatedFraction);
                if (i2 != 0) {
                    int i4 = (int) ((1.0f - animatedFraction) * i2);
                    zbbVar.L0(i + i4);
                    zbbVar.i1.setTranslationY(i4);
                    return;
                }
                return;
        }
    }
}
