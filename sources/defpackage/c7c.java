package defpackage;

import android.animation.ValueAnimator;
public final class c7c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final e7c b;

    public c7c(e7c e7cVar, byte b) {
        this.a = b;
        this.b = e7cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        e7c e7cVar = this.b;
        switch (b) {
            case 0:
                oo4 oo4Var = e7cVar.f;
                oo4Var.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                oo4Var.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                oo4Var.invalidate();
                return;
            default:
                e7cVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e7cVar.h();
                return;
        }
    }
}
