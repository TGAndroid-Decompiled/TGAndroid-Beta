package defpackage;

import android.animation.ValueAnimator;
public final class dkb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nlb b;

    public dkb(nlb nlbVar, byte b) {
        this.a = b;
        this.b = nlbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nlb nlbVar = this.b;
        switch (b) {
            case 0:
                nlbVar.N0.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                nlbVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                nlbVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                nlbVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                nlbVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                nlbVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nlbVar.m();
                nlbVar.r.invalidate();
                nlbVar.n.invalidate();
                return;
        }
    }
}
