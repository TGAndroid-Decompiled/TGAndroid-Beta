package defpackage;

import android.animation.ValueAnimator;
public final class dbc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fbc b;

    public dbc(fbc fbcVar, byte b) {
        this.a = b;
        this.b = fbcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fbc fbcVar = this.b;
        switch (b) {
            case 0:
                ls1 ls1Var = fbcVar.f;
                ls1Var.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ls1Var.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ls1Var.invalidate();
                return;
            default:
                fbcVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fbcVar.h();
                return;
        }
    }
}
