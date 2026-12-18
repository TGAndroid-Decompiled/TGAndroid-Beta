package defpackage;

import android.animation.ValueAnimator;
public final class vtb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ytb b;

    public vtb(ytb ytbVar, byte b) {
        this.a = b;
        this.b = ytbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ytb ytbVar = this.b;
        switch (b) {
            case 0:
                kub kubVar = ytbVar.m0;
                kubVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kubVar.V();
                return;
            default:
                kub kubVar2 = ytbVar.m0;
                kubVar2.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kubVar2.V();
                return;
        }
    }
}
