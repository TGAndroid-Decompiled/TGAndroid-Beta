package defpackage;

import android.animation.ValueAnimator;
public final class egb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nhb b;

    public egb(nhb nhbVar, byte b) {
        this.a = b;
        this.b = nhbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nhb nhbVar = this.b;
        switch (b) {
            case 0:
                nhbVar.N0.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                nhbVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                nhbVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                nhbVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                nhbVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                nhbVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nhbVar.m();
                nhbVar.r.invalidate();
                nhbVar.n.invalidate();
                return;
        }
    }
}
