package defpackage;

import android.animation.ValueAnimator;
public final class cx implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fx b;

    public cx(fx fxVar, byte b) {
        this.a = b;
        this.b = fxVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fx fxVar = this.b;
        switch (b) {
            case 0:
                fxVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fxVar.c.invalidate();
                fxVar.u();
                fxVar.r();
                return;
            case 1:
                fxVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fxVar.A();
                fxVar.u();
                fxVar.r();
                return;
            default:
                fxVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!fxVar.n) {
                    fxVar.A();
                }
                fxVar.u();
                fxVar.r();
                return;
        }
    }
}
