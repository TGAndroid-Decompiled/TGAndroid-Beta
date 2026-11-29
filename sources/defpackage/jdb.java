package defpackage;

import android.animation.ValueAnimator;
public final class jdb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final seb b;

    public jdb(seb sebVar, byte b) {
        this.a = b;
        this.b = sebVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        seb sebVar = this.b;
        switch (b) {
            case 0:
                sebVar.N0.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                sebVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                sebVar.s1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                sebVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                sebVar.t1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                sebVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sebVar.m();
                sebVar.r.invalidate();
                sebVar.n.invalidate();
                return;
        }
    }
}
