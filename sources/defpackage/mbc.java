package defpackage;

import android.animation.ValueAnimator;
public final class mbc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final obc b;

    public mbc(obc obcVar, byte b) {
        this.a = b;
        this.b = obcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        obc obcVar = this.b;
        switch (b) {
            case 0:
                ls1 ls1Var = obcVar.f;
                ls1Var.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ls1Var.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ls1Var.invalidate();
                return;
            default:
                obcVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                obcVar.h();
                return;
        }
    }
}
