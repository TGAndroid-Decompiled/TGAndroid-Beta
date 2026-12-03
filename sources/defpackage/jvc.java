package defpackage;

import android.animation.ValueAnimator;
public final class jvc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ywc b;

    public jvc(ywc ywcVar, byte b) {
        this.a = b;
        this.b = ywcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ywc ywcVar = this.b;
        switch (b) {
            case 0:
                ywcVar.S0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                ywcVar.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ywcVar.b1();
                return;
        }
    }
}
