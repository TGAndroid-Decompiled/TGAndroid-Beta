package defpackage;

import android.animation.ValueAnimator;
public final class ltb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final uub b;

    public ltb(uub uubVar, byte b) {
        this.a = b;
        this.b = uubVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        uub uubVar = this.b;
        switch (b) {
            case 0:
                uubVar.Q0.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                uubVar.v1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                uubVar.v1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                uubVar.w1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                uubVar.w1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                uubVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uubVar.m();
                uubVar.r.invalidate();
                uubVar.n.invalidate();
                return;
        }
    }
}
