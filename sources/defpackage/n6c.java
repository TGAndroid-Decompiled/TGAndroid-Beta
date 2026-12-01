package defpackage;

import android.animation.ValueAnimator;
public final class n6c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final p6c b;

    public n6c(p6c p6cVar, byte b) {
        this.a = b;
        this.b = p6cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        p6c p6cVar = this.b;
        switch (b) {
            case 0:
                p6cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p6cVar.h();
                p6cVar.g();
                return;
            default:
                p6cVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                p6cVar.h.invalidate();
                return;
        }
    }
}
