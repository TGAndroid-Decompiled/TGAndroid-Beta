package defpackage;

import android.animation.ValueAnimator;
public final class gxc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wyc b;

    public gxc(wyc wycVar, byte b) {
        this.a = b;
        this.b = wycVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wyc wycVar = this.b;
        switch (b) {
            case 0:
                wycVar.S0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                wycVar.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wycVar.b1();
                return;
        }
    }
}
