package defpackage;

import android.animation.ValueAnimator;
public final class bib implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final kjb b;

    public bib(kjb kjbVar, byte b) {
        this.a = b;
        this.b = kjbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kjb kjbVar = this.b;
        switch (b) {
            case 0:
                kjbVar.N0.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                kjbVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                kjbVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                kjbVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                kjbVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                kjbVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kjbVar.m();
                kjbVar.r.invalidate();
                kjbVar.n.invalidate();
                return;
        }
    }
}
