package defpackage;

import android.animation.ValueAnimator;
public final class b7c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final d7c b;

    public b7c(d7c d7cVar, byte b) {
        this.a = b;
        this.b = d7cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d7c d7cVar = this.b;
        switch (b) {
            case 0:
                no4 no4Var = d7cVar.f;
                no4Var.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                no4Var.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                no4Var.invalidate();
                return;
            default:
                d7cVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d7cVar.h();
                return;
        }
    }
}
