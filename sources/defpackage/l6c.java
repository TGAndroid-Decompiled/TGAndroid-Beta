package defpackage;

import android.animation.ValueAnimator;
public final class l6c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final n6c b;

    public l6c(n6c n6cVar, byte b) {
        this.a = b;
        this.b = n6cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        n6c n6cVar = this.b;
        switch (b) {
            case 0:
                n6cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n6cVar.h();
                n6cVar.g();
                return;
            default:
                n6cVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                n6cVar.h.invalidate();
                return;
        }
    }
}
