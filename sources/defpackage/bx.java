package defpackage;

import android.animation.ValueAnimator;
public final class bx implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ex b;

    public bx(ex exVar, byte b) {
        this.a = b;
        this.b = exVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ex exVar = this.b;
        switch (b) {
            case 0:
                exVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                exVar.c.invalidate();
                exVar.u();
                exVar.r();
                return;
            case 1:
                exVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                exVar.A();
                exVar.u();
                exVar.r();
                return;
            default:
                exVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!exVar.n) {
                    exVar.A();
                }
                exVar.u();
                exVar.r();
                return;
        }
    }
}
