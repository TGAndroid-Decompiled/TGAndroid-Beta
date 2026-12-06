package defpackage;

import android.animation.ValueAnimator;
public final class hx implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final kx b;

    public hx(kx kxVar, byte b) {
        this.a = b;
        this.b = kxVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kx kxVar = this.b;
        switch (b) {
            case 0:
                kxVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kxVar.c.invalidate();
                kxVar.s();
                kxVar.r();
                return;
            case 1:
                kxVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kxVar.A();
                kxVar.s();
                kxVar.r();
                return;
            default:
                kxVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!kxVar.n) {
                    kxVar.A();
                }
                kxVar.s();
                kxVar.r();
                return;
        }
    }
}
