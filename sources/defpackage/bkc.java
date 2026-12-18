package defpackage;

import android.animation.ValueAnimator;
public final class bkc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final dkc b;

    public bkc(dkc dkcVar, byte b) {
        this.a = b;
        this.b = dkcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dkc dkcVar = this.b;
        switch (b) {
            case 0:
                dkcVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dkcVar.h();
                dkcVar.g();
                return;
            default:
                dkcVar.P = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                dkcVar.h.invalidate();
                return;
        }
    }
}
