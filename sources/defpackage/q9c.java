package defpackage;

import android.animation.ValueAnimator;
public final class q9c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final s9c b;

    public q9c(s9c s9cVar, byte b) {
        this.a = b;
        this.b = s9cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        s9c s9cVar = this.b;
        switch (b) {
            case 0:
                ep4 ep4Var = s9cVar.f;
                ep4Var.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ep4Var.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ep4Var.invalidate();
                return;
            default:
                s9cVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s9cVar.h();
                return;
        }
    }
}
