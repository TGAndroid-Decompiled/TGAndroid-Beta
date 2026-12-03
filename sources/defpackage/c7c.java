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
                po4 po4Var = e7cVar.f;
                po4Var.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                po4Var.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                po4Var.invalidate();
                return;
            default:
                e7cVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e7cVar.h();
                return;
        }
    }
}
