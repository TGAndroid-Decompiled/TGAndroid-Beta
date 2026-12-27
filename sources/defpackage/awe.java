package defpackage;

import android.animation.ValueAnimator;
public final class awe implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pxe b;

    public awe(pxe pxeVar, byte b) {
        this.a = b;
        this.b = pxeVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pxe pxeVar = this.b;
        switch (b) {
            case 0:
                pxeVar.c1(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                pxeVar.T0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pxeVar.m1();
                return;
        }
    }
}
