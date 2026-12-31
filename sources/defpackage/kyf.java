package defpackage;

import android.animation.ValueAnimator;
public final class kyf implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wzf b;

    public kyf(wzf wzfVar, byte b) {
        this.a = b;
        this.b = wzfVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wzf wzfVar = this.b;
        switch (b) {
            case 0:
                wzfVar.c1(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                wzfVar.T0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wzfVar.m1();
                return;
        }
    }
}
