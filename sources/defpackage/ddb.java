package defpackage;

import android.animation.ValueAnimator;
public final class ddb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jeb b;

    public ddb(jeb jebVar, byte b) {
        this.a = b;
        this.b = jebVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jeb jebVar = this.b;
        switch (b) {
            case 0:
                jebVar.N0.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                jebVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                jebVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                jebVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                jebVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                jebVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jebVar.m();
                jebVar.r.invalidate();
                jebVar.n.invalidate();
                return;
        }
    }
}
