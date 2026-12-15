package defpackage;

import android.animation.ValueAnimator;
public final class kbc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final mbc b;

    public kbc(mbc mbcVar, byte b) {
        this.a = b;
        this.b = mbcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mbc mbcVar = this.b;
        switch (b) {
            case 0:
                ls1 ls1Var = mbcVar.f;
                ls1Var.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ls1Var.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ls1Var.invalidate();
                return;
            default:
                mbcVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mbcVar.h();
                return;
        }
    }
}
