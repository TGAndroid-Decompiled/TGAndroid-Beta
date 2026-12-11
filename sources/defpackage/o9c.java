package defpackage;

import android.animation.ValueAnimator;
public final class o9c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final q9c b;

    public o9c(q9c q9cVar, byte b) {
        this.a = b;
        this.b = q9cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        q9c q9cVar = this.b;
        switch (b) {
            case 0:
                q9cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q9cVar.h();
                q9cVar.g();
                return;
            default:
                q9cVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                q9cVar.h.invalidate();
                return;
        }
    }
}
