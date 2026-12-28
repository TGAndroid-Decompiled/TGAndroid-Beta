package defpackage;

import android.animation.ValueAnimator;
public final class bkb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ekb b;

    public bkb(ekb ekbVar, byte b) {
        this.a = b;
        this.b = ekbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ekb ekbVar = this.b;
        switch (b) {
            case 0:
                qkb qkbVar = ekbVar.m0;
                qkbVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qkbVar.V();
                return;
            default:
                qkb qkbVar2 = ekbVar.m0;
                qkbVar2.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qkbVar2.V();
                return;
        }
    }
}
