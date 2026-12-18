package defpackage;

import android.animation.ValueAnimator;
public final class ox implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rx b;

    public ox(rx rxVar, byte b) {
        this.a = b;
        this.b = rxVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rx rxVar = this.b;
        switch (b) {
            case 0:
                rxVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rxVar.c.invalidate();
                rxVar.u();
                rxVar.r();
                return;
            case 1:
                rxVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rxVar.A();
                rxVar.u();
                rxVar.r();
                return;
            default:
                rxVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!rxVar.n) {
                    rxVar.A();
                }
                rxVar.u();
                rxVar.r();
                return;
        }
    }
}
