package defpackage;

import android.animation.ValueAnimator;
public final class q8c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final s8c b;

    public q8c(s8c s8cVar, byte b) {
        this.a = b;
        this.b = s8cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        s8c s8cVar = this.b;
        switch (b) {
            case 0:
                xo4 xo4Var = s8cVar.f;
                xo4Var.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                xo4Var.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                xo4Var.invalidate();
                return;
            default:
                s8cVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s8cVar.h();
                return;
        }
    }
}
