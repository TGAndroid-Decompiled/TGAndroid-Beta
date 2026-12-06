package defpackage;

import android.animation.ValueAnimator;
public final class cab implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fab b;

    public cab(fab fabVar, byte b) {
        this.a = b;
        this.b = fabVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fab fabVar = this.b;
        switch (b) {
            case 0:
                fabVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fabVar.invalidate();
                return;
            case 1:
                fabVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                fabVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fabVar.invalidate();
                return;
        }
    }
}
