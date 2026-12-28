package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class po implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;

    public po(Object obj, int i, int i2, byte b) {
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
                uo uoVar = (uo) obj;
                uoVar.getClass();
                uoVar.u(ro2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                uoVar.invalidateSelf();
                return;
            case 1:
                int U0 = nm.U0(valueAnimator.getAnimatedFraction(), 1.0f, i2, i);
                sa9 sa9Var = ((si5) obj).f;
                sa9Var.setColorFilter(new PorterDuffColorFilter(U0, PorterDuff.Mode.SRC_IN));
                aje.G1(sa9Var.getDrawable(), U0 & 620756991, true);
                return;
            case 2:
                t56 t56Var = (t56) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t56Var.p1.a = ro2.f(floatValue, i2, i);
                t56Var.G0.invalidate();
                return;
            case 3:
                y58 y58Var = (y58) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y58Var.g1.a = ro2.f(floatValue2, i2, i);
                y58Var.x0.invalidate();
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
                tcb tcbVar = (tcb) ((vk8) obj).b;
                tcbVar.l1.setAlpha(animatedFraction);
                tcbVar.p1.setAlpha(animatedFraction);
                if (i2 != 0) {
                    int i4 = (int) ((1.0f - animatedFraction) * i2);
                    tcbVar.M0(i + i4);
                    tcbVar.l1.setTranslationY(i4);
                    return;
                }
                return;
        }
    }
}
