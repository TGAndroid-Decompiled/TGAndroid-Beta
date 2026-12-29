package defpackage;

import android.animation.ValueAnimator;
public final class jkb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rlb b;

    public jkb(rlb rlbVar, byte b) {
        this.a = b;
        this.b = rlbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rlb rlbVar = this.b;
        switch (b) {
            case 0:
                rlbVar.Q0.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                rlbVar.v1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                rlbVar.v1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                rlbVar.w1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                rlbVar.w1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                rlbVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rlbVar.m();
                rlbVar.r.invalidate();
                rlbVar.n.invalidate();
                return;
        }
    }
}
