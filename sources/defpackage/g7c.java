package defpackage;

import android.animation.ValueAnimator;
public final class g7c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final i7c b;

    public g7c(i7c i7cVar, byte b) {
        this.a = b;
        this.b = i7cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        i7c i7cVar = this.b;
        switch (b) {
            case 0:
                i7cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i7cVar.h();
                i7cVar.g();
                return;
            default:
                i7cVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                i7cVar.h.invalidate();
                return;
        }
    }
}
