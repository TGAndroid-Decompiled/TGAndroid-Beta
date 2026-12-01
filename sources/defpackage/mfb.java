package defpackage;

import android.animation.ValueAnimator;
public final class mfb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vgb b;

    public mfb(vgb vgbVar, byte b) {
        this.a = b;
        this.b = vgbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vgb vgbVar = this.b;
        switch (b) {
            case 0:
                vgbVar.N0.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                vgbVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                vgbVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                vgbVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                vgbVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                vgbVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vgbVar.m();
                vgbVar.r.invalidate();
                vgbVar.n.invalidate();
                return;
        }
    }
}
