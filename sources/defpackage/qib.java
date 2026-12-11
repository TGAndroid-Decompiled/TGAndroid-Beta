package defpackage;

import android.animation.ValueAnimator;
public final class qib implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bkb b;

    public qib(bkb bkbVar, byte b) {
        this.a = b;
        this.b = bkbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bkb bkbVar = this.b;
        switch (b) {
            case 0:
                bkbVar.N0.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                bkbVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                bkbVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                bkbVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                bkbVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                bkbVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bkbVar.m();
                bkbVar.r.invalidate();
                bkbVar.n.invalidate();
                return;
        }
    }
}
