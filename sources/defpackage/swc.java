package defpackage;

import android.animation.ValueAnimator;
public final class swc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final twc b;

    public swc(twc twcVar, byte b) {
        this.a = b;
        this.b = twcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        twc twcVar = this.b;
        switch (b) {
            case 0:
                twcVar.getClass();
                twcVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                twcVar.a(twcVar.S, twcVar.T);
                return;
            default:
                twcVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                twcVar.invalidate();
                return;
        }
    }
}
