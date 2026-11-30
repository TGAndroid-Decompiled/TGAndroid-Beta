package defpackage;

import android.animation.ValueAnimator;
public final class g5c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final i5c b;

    public g5c(i5c i5cVar, byte b) {
        this.a = b;
        this.b = i5cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        i5c i5cVar = this.b;
        switch (b) {
            case 0:
                i5cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i5cVar.h();
                i5cVar.g();
                return;
            default:
                i5cVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                i5cVar.h.invalidate();
                return;
        }
    }
}
