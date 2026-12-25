package defpackage;

import android.animation.ValueAnimator;
public final class jbd implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ycd b;

    public jbd(ycd ycdVar, byte b) {
        this.a = b;
        this.b = ycdVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ycd ycdVar = this.b;
        switch (b) {
            case 0:
                ycdVar.c1(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                ycdVar.T0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ycdVar.m1();
                return;
        }
    }
}
