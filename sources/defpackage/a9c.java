package defpackage;

import android.animation.ValueAnimator;
public final class a9c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final c9c b;

    public a9c(c9c c9cVar, byte b) {
        this.a = b;
        this.b = c9cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        c9c c9cVar = this.b;
        switch (b) {
            case 0:
                c9cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c9cVar.h();
                c9cVar.g();
                return;
            default:
                c9cVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                c9cVar.h.invalidate();
                return;
        }
    }
}
