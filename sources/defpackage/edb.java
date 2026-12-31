package defpackage;

import android.animation.ValueAnimator;
public final class edb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final neb b;

    public edb(neb nebVar, byte b) {
        this.a = b;
        this.b = nebVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        neb nebVar = this.b;
        switch (b) {
            case 0:
                nebVar.Q0.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                nebVar.v1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                nebVar.v1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                nebVar.w1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                nebVar.w1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                nebVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nebVar.m();
                nebVar.r.invalidate();
                nebVar.n.invalidate();
                return;
        }
    }
}
