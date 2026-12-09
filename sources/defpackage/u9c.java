package defpackage;

import android.animation.ValueAnimator;
public final class u9c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final w9c b;

    public u9c(w9c w9cVar, byte b) {
        this.a = b;
        this.b = w9cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        w9c w9cVar = this.b;
        switch (b) {
            case 0:
                w9cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w9cVar.h();
                w9cVar.g();
                return;
            default:
                w9cVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                w9cVar.h.invalidate();
                return;
        }
    }
}
