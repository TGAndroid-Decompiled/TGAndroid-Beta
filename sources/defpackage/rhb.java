package defpackage;

import android.animation.ValueAnimator;
public final class rhb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bjb b;

    public rhb(bjb bjbVar, byte b) {
        this.a = b;
        this.b = bjbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bjb bjbVar = this.b;
        switch (b) {
            case 0:
                bjbVar.N0.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                bjbVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                bjbVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                bjbVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                bjbVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                bjbVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bjbVar.m();
                bjbVar.r.invalidate();
                bjbVar.n.invalidate();
                return;
        }
    }
}
