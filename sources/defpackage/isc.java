package defpackage;

import android.animation.ValueAnimator;
public final class isc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ytc b;

    public isc(ytc ytcVar, byte b) {
        this.a = b;
        this.b = ytcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ytc ytcVar = this.b;
        switch (b) {
            case 0:
                ytcVar.P0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                ytcVar.L0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ytcVar.X0();
                return;
        }
    }
}
