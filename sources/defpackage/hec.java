package defpackage;

import android.animation.ValueAnimator;
public final class hec implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jec b;

    public hec(jec jecVar, byte b) {
        this.a = b;
        this.b = jecVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jec jecVar = this.b;
        switch (b) {
            case 0:
                jecVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jecVar.h();
                jecVar.g();
                return;
            default:
                jecVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                jecVar.h.invalidate();
                return;
        }
    }
}
