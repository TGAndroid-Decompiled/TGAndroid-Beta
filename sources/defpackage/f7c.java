package defpackage;

import android.animation.ValueAnimator;
public final class f7c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final h7c b;

    public f7c(h7c h7cVar, byte b) {
        this.a = b;
        this.b = h7cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        h7c h7cVar = this.b;
        switch (b) {
            case 0:
                h7cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h7cVar.h();
                h7cVar.g();
                return;
            default:
                h7cVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                h7cVar.h.invalidate();
                return;
        }
    }
}
