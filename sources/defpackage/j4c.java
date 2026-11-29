package defpackage;

import android.animation.ValueAnimator;
public final class j4c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final l4c b;

    public j4c(l4c l4cVar, byte b) {
        this.a = b;
        this.b = l4cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        l4c l4cVar = this.b;
        switch (b) {
            case 0:
                l4cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l4cVar.h();
                l4cVar.g();
                return;
            default:
                l4cVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                l4cVar.h.invalidate();
                return;
        }
    }
}
