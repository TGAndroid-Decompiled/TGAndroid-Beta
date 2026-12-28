package defpackage;

import android.animation.ValueAnimator;
public final class oc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sc b;

    public oc(sc scVar, byte b) {
        this.a = b;
        this.b = scVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sc scVar = this.b;
        switch (b) {
            case 0:
                scVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                scVar.invalidate();
                return;
            case 1:
                scVar.f(valueAnimator);
                return;
            case 2:
                scVar.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            default:
                scVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
        }
    }
}
