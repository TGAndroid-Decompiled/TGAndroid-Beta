package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class ep implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;

    public ep(Object obj, int i, int i2, byte b) {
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
                jp jpVar = (jp) obj;
                jpVar.getClass();
                jpVar.u(or2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                jpVar.invalidateSelf();
                return;
            case 1:
                int U0 = cn.U0(valueAnimator.getAnimatedFraction(), 1.0f, i2, i);
                yj9 yj9Var = ((mo5) obj).f;
                yj9Var.setColorFilter(new PorterDuffColorFilter(U0, PorterDuff.Mode.SRC_IN));
                l8c.G1(yj9Var.getDrawable(), U0 & 620756991, true);
                return;
            case 2:
                zb6 zb6Var = (zb6) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zb6Var.p1.a = or2.f(floatValue, i2, i);
                zb6Var.G0.invalidate();
                return;
            case 3:
                xd8 xd8Var = (xd8) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xd8Var.g1.a = or2.f(floatValue2, i2, i);
                xd8Var.x0.invalidate();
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
                iob iobVar = (iob) ((jt8) obj).b;
                iobVar.l1.setAlpha(animatedFraction);
                iobVar.p1.setAlpha(animatedFraction);
                if (i2 != 0) {
                    int i4 = (int) ((1.0f - animatedFraction) * i2);
                    iobVar.M0(i + i4);
                    iobVar.l1.setTranslationY(i4);
                    return;
                }
                return;
        }
    }
}
