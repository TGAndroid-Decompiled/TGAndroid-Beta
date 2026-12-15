package defpackage;

import android.animation.ValueAnimator;
public final class pkb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zlb b;

    public pkb(zlb zlbVar, byte b) {
        this.a = b;
        this.b = zlbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zlb zlbVar = this.b;
        switch (b) {
            case 0:
                zlbVar.N0.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                zlbVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                zlbVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                zlbVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                zlbVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                zlbVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zlbVar.m();
                zlbVar.r.invalidate();
                zlbVar.n.invalidate();
                return;
        }
    }
}
