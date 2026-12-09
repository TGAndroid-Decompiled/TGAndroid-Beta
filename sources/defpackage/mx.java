package defpackage;

import android.animation.ValueAnimator;
public final class mx implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final px b;

    public mx(px pxVar, byte b) {
        this.a = b;
        this.b = pxVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        px pxVar = this.b;
        switch (b) {
            case 0:
                pxVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pxVar.c.invalidate();
                pxVar.t();
                pxVar.r();
                return;
            case 1:
                pxVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pxVar.A();
                pxVar.t();
                pxVar.r();
                return;
            default:
                pxVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!pxVar.n) {
                    pxVar.A();
                }
                pxVar.t();
                pxVar.r();
                return;
        }
    }
}
