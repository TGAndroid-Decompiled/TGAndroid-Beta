package defpackage;

import android.animation.ValueAnimator;
public final class jub implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final svb b;

    public jub(svb svbVar, byte b) {
        this.a = b;
        this.b = svbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        svb svbVar = this.b;
        switch (b) {
            case 0:
                svbVar.Q0.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                svbVar.v1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                svbVar.v1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                svbVar.w1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                svbVar.w1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                svbVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                svbVar.m();
                svbVar.r.invalidate();
                svbVar.n.invalidate();
                return;
        }
    }
}
