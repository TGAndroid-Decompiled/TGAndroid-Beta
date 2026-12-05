package defpackage;

import android.animation.ValueAnimator;
public final class u8c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final w8c b;

    public u8c(w8c w8cVar, byte b) {
        this.a = b;
        this.b = w8cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        w8c w8cVar = this.b;
        switch (b) {
            case 0:
                w8cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w8cVar.h();
                w8cVar.g();
                return;
            default:
                w8cVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                w8cVar.h.invalidate();
                return;
        }
    }
}
