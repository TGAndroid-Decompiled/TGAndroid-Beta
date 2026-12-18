package defpackage;

import android.animation.ValueAnimator;
public final class gsb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qtb b;

    public gsb(qtb qtbVar, byte b) {
        this.a = b;
        this.b = qtbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qtb qtbVar = this.b;
        switch (b) {
            case 0:
                qtbVar.Q0.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                qtbVar.v1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                qtbVar.v1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                qtbVar.w1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                qtbVar.w1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                qtbVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qtbVar.m();
                qtbVar.r.invalidate();
                qtbVar.n.invalidate();
                return;
        }
    }
}
