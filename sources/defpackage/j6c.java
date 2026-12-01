package defpackage;

import android.animation.ValueAnimator;
public final class j6c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final l6c b;

    public j6c(l6c l6cVar, byte b) {
        this.a = b;
        this.b = l6cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        l6c l6cVar = this.b;
        switch (b) {
            case 0:
                un4 un4Var = l6cVar.f;
                un4Var.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                un4Var.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                un4Var.invalidate();
                return;
            default:
                l6cVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l6cVar.h();
                return;
        }
    }
}
