package defpackage;

import android.animation.ValueAnimator;
public final class juc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zvc b;

    public juc(zvc zvcVar, byte b) {
        this.a = b;
        this.b = zvcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zvc zvcVar = this.b;
        switch (b) {
            case 0:
                zvcVar.R0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                zvcVar.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zvcVar.a1();
                return;
        }
    }
}
