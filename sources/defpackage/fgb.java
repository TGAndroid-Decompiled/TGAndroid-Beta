package defpackage;

import android.animation.ValueAnimator;
public final class fgb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ohb b;

    public fgb(ohb ohbVar, byte b) {
        this.a = b;
        this.b = ohbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ohb ohbVar = this.b;
        switch (b) {
            case 0:
                ohbVar.N0.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                ohbVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                ohbVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                ohbVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                ohbVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                ohbVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ohbVar.m();
                ohbVar.r.invalidate();
                ohbVar.n.invalidate();
                return;
        }
    }
}
