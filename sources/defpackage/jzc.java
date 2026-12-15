package defpackage;

import android.animation.ValueAnimator;
public final class jzc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final z0d b;

    public jzc(z0d z0dVar, byte b) {
        this.a = b;
        this.b = z0dVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        z0d z0dVar = this.b;
        switch (b) {
            case 0:
                z0dVar.T0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                z0dVar.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z0dVar.c1();
                return;
        }
    }
}
