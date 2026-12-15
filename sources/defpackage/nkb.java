package defpackage;

import android.animation.ValueAnimator;
public final class nkb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xlb b;

    public nkb(xlb xlbVar, byte b) {
        this.a = b;
        this.b = xlbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xlb xlbVar = this.b;
        switch (b) {
            case 0:
                xlbVar.N0.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                xlbVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                xlbVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                xlbVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                xlbVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                xlbVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xlbVar.m();
                xlbVar.r.invalidate();
                xlbVar.n.invalidate();
                return;
        }
    }
}
