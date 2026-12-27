package defpackage;

import android.animation.ValueAnimator;
public final class bub implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final lvb b;

    public bub(lvb lvbVar, byte b) {
        this.a = b;
        this.b = lvbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lvb lvbVar = this.b;
        switch (b) {
            case 0:
                lvbVar.Q0.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                lvbVar.v1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                lvbVar.v1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                lvbVar.w1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                lvbVar.w1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                lvbVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lvbVar.m();
                lvbVar.r.invalidate();
                lvbVar.n.invalidate();
                return;
        }
    }
}
