package defpackage;

import android.animation.ValueAnimator;
public final class nmf implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final cof b;

    public nmf(cof cofVar, byte b) {
        this.a = b;
        this.b = cofVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cof cofVar = this.b;
        switch (b) {
            case 0:
                cofVar.c1(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                cofVar.T0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cofVar.m1();
                return;
        }
    }
}
