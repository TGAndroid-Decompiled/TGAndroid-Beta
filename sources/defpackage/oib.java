package defpackage;

import android.animation.ValueAnimator;
public final class oib implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xjb b;

    public oib(xjb xjbVar, byte b) {
        this.a = b;
        this.b = xjbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xjb xjbVar = this.b;
        switch (b) {
            case 0:
                xjbVar.Q0.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                xjbVar.v1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                xjbVar.v1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                xjbVar.w1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                xjbVar.w1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                xjbVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xjbVar.m();
                xjbVar.r.invalidate();
                xjbVar.n.invalidate();
                return;
        }
    }
}
