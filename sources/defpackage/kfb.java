package defpackage;

import android.animation.ValueAnimator;
public final class kfb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ugb b;

    public kfb(ugb ugbVar, byte b) {
        this.a = b;
        this.b = ugbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ugb ugbVar = this.b;
        switch (b) {
            case 0:
                ugbVar.N0.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                ugbVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                ugbVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                ugbVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                ugbVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                ugbVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ugbVar.m();
                ugbVar.r.invalidate();
                ugbVar.n.invalidate();
                return;
        }
    }
}
