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
                ioVar.u(hp2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                ioVar.invalidateSelf();
                return;
            case 1:
                int T0 = bm.T0(valueAnimator.getAnimatedFraction(), 1.0f, i2, i);
                jb9 jb9Var = ((mi5) obj).f;
                jb9Var.setColorFilter(new PorterDuffColorFilter(T0, PorterDuff.Mode.SRC_IN));
                gyb.F1(jb9Var.getDrawable(), T0 & 620756991, true);
                return;
            case 2:
                m56 m56Var = (m56) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m56Var.l1.a = hp2.f(floatValue, i2, i);
                m56Var.D0.invalidate();
                return;
            case 3:
                u58 u58Var = (u58) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u58Var.b1.a = hp2.f(floatValue2, i2, i);
                u58Var.u0.invalidate();
                return;
            case 4:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i3 = ScrollSlidingTextTabStrip.q0;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                scrollSlidingTextTabStrip.a0 = i2 * floatValue3;
                scrollSlidingTextTabStrip.b0 = i * floatValue3;
                scrollSlidingTextTabStrip.a.invalidate();
                scrollSlidingTextTabStrip.invalidate();
                return;
            default:
                float animatedFraction = valueAnimator.getAnimatedFraction();
                seb sebVar = (seb) ((fl8) obj).b;
                sebVar.i1.setAlpha(animatedFraction);
                sebVar.m1.setAlpha(animatedFraction);
                if (i2 != 0) {
                    int i4 = (int) ((1.0f - animatedFraction) * i2);
                    sebVar.L0(i + i4);
                    sebVar.i1.setTranslationY(i4);
                    return;
                }
                return;
        }
    }
}
