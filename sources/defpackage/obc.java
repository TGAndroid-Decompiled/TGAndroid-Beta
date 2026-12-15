package defpackage;

import android.animation.ValueAnimator;
public final class obc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qbc b;

    public obc(qbc qbcVar, byte b) {
        this.a = b;
        this.b = qbcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qbc qbcVar = this.b;
        switch (b) {
            case 0:
                ls1 ls1Var = qbcVar.f;
                ls1Var.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ls1Var.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ls1Var.invalidate();
                return;
            default:
                qbcVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qbcVar.h();
                return;
        }
    }
}
