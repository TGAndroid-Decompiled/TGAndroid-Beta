package defpackage;

import android.animation.ValueAnimator;
public final class geb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qfb b;

    public geb(qfb qfbVar, byte b) {
        this.a = b;
        this.b = qfbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qfb qfbVar = this.b;
        switch (b) {
            case 0:
                qfbVar.N0.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                qfbVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                qfbVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                qfbVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                qfbVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                qfbVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qfbVar.m();
                qfbVar.r.invalidate();
                qfbVar.n.invalidate();
                return;
        }
    }
}
