package defpackage;

import android.animation.ValueAnimator;
public final class jcb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final mcb b;

    public jcb(mcb mcbVar, byte b) {
        this.a = b;
        this.b = mcbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mcb mcbVar = this.b;
        switch (b) {
            case 0:
                mcbVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mcbVar.invalidate();
                return;
            case 1:
                mcbVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                mcbVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mcbVar.invalidate();
                return;
        }
    }
}
