package defpackage;

import android.animation.ValueAnimator;
public final class ifb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rgb b;

    public ifb(rgb rgbVar, byte b) {
        this.a = b;
        this.b = rgbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rgb rgbVar = this.b;
        switch (b) {
            case 0:
                rgbVar.N0.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                rgbVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                rgbVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                rgbVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                rgbVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                rgbVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rgbVar.m();
                rgbVar.r.invalidate();
                rgbVar.n.invalidate();
                return;
        }
    }
}
