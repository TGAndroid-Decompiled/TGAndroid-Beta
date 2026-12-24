package defpackage;

import android.animation.ValueAnimator;
public final class nmb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xnb b;

    public nmb(xnb xnbVar, byte b) {
        this.a = b;
        this.b = xnbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xnb xnbVar = this.b;
        switch (b) {
            case 0:
                xnbVar.N0.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                xnbVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                xnbVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                xnbVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                xnbVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                xnbVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xnbVar.m();
                xnbVar.r.invalidate();
                xnbVar.n.invalidate();
                return;
        }
    }
}
