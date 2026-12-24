package defpackage;

import android.animation.ValueAnimator;
public final class dec implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fec b;

    public dec(fec fecVar, byte b) {
        this.a = b;
        this.b = fecVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fec fecVar = this.b;
        switch (b) {
            case 0:
                es1 es1Var = fecVar.f;
                es1Var.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                es1Var.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                es1Var.invalidate();
                return;
            default:
                fecVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fecVar.h();
                return;
        }
    }
}
