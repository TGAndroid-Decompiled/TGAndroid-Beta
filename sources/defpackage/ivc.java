package defpackage;

import android.animation.ValueAnimator;
public final class ivc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xwc b;

    public ivc(xwc xwcVar, byte b) {
        this.a = b;
        this.b = xwcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xwc xwcVar = this.b;
        switch (b) {
            case 0:
                xwcVar.S0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                xwcVar.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xwcVar.b1();
                return;
        }
    }
}
