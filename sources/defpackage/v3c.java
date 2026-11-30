package defpackage;

import android.animation.ValueAnimator;
public final class v3c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final x3c b;

    public v3c(x3c x3cVar, byte b) {
        this.a = b;
        this.b = x3cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        x3c x3cVar = this.b;
        switch (b) {
            case 0:
                sm4 sm4Var = x3cVar.f;
                sm4Var.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                sm4Var.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                sm4Var.invalidate();
                return;
            default:
                x3cVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x3cVar.h();
                return;
        }
    }
}
