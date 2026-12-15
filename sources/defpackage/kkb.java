package defpackage;

import android.animation.ValueAnimator;
public final class kkb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ulb b;

    public kkb(ulb ulbVar, byte b) {
        this.a = b;
        this.b = ulbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ulb ulbVar = this.b;
        switch (b) {
            case 0:
                ulbVar.N0.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                ulbVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                ulbVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                ulbVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                ulbVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                ulbVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ulbVar.m();
                ulbVar.r.invalidate();
                ulbVar.n.invalidate();
                return;
        }
    }
}
