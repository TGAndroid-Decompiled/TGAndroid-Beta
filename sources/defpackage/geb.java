package defpackage;

import android.animation.ValueAnimator;
public final class geb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jeb b;

    public geb(jeb jebVar, byte b) {
        this.a = b;
        this.b = jebVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jeb jebVar = this.b;
        switch (b) {
            case 0:
                jebVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jebVar.invalidate();
                return;
            case 1:
                jebVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                jebVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jebVar.invalidate();
                return;
        }
    }
}
