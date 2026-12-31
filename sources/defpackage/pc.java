package defpackage;

import android.animation.ValueAnimator;
public final class pc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final uc b;

    public pc(uc ucVar, byte b) {
        this.a = b;
        this.b = ucVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        uc ucVar = this.b;
        switch (b) {
            case 0:
                ucVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ucVar.invalidate();
                return;
            case 1:
                ucVar.f(valueAnimator);
                return;
            case 2:
                ucVar.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            default:
                ucVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
        }
    }
}
