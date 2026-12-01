package defpackage;

import android.animation.ValueAnimator;
public final class i6c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final k6c b;

    public i6c(k6c k6cVar, byte b) {
        this.a = b;
        this.b = k6cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        k6c k6cVar = this.b;
        switch (b) {
            case 0:
                k6cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k6cVar.h();
                k6cVar.g();
                return;
            default:
                k6cVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                k6cVar.h.invalidate();
                return;
        }
    }
}
