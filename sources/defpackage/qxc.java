package defpackage;

import android.animation.ValueAnimator;
public final class qxc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hzc b;

    public qxc(hzc hzcVar, byte b) {
        this.a = b;
        this.b = hzcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hzc hzcVar = this.b;
        switch (b) {
            case 0:
                hzcVar.T0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                hzcVar.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hzcVar.c1();
                return;
        }
    }
}
