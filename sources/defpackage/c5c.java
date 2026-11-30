package defpackage;

import android.animation.ValueAnimator;
public final class c5c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final e5c b;

    public c5c(e5c e5cVar, byte b) {
        this.a = b;
        this.b = e5cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        e5c e5cVar = this.b;
        switch (b) {
            case 0:
                xm4 xm4Var = e5cVar.f;
                xm4Var.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                xm4Var.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                xm4Var.invalidate();
                return;
            default:
                e5cVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e5cVar.h();
                return;
        }
    }
}
