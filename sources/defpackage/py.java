package defpackage;

import android.animation.ValueAnimator;
public final class py implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sy b;

    public py(sy syVar, byte b) {
        this.a = b;
        this.b = syVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sy syVar = this.b;
        switch (b) {
            case 0:
                syVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                syVar.c.invalidate();
                syVar.u();
                syVar.r();
                return;
            case 1:
                syVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                syVar.A();
                syVar.u();
                syVar.r();
                return;
            default:
                syVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!syVar.n) {
                    syVar.A();
                }
                syVar.u();
                syVar.r();
                return;
        }
    }
}
