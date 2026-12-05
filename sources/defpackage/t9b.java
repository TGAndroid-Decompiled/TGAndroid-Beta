package defpackage;

import android.animation.ValueAnimator;
public final class t9b implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final w9b b;

    public t9b(w9b w9bVar, byte b) {
        this.a = b;
        this.b = w9bVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        w9b w9bVar = this.b;
        switch (b) {
            case 0:
                w9bVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w9bVar.invalidate();
                return;
            case 1:
                w9bVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                w9bVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w9bVar.invalidate();
                return;
        }
    }
}
