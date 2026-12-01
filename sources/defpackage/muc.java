package defpackage;

import android.animation.ValueAnimator;
public final class muc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final cwc b;

    public muc(cwc cwcVar, byte b) {
        this.a = b;
        this.b = cwcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cwc cwcVar = this.b;
        switch (b) {
            case 0:
                cwcVar.R0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                cwcVar.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cwcVar.a1();
                return;
        }
    }
}
