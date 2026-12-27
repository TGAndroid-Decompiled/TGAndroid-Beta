package defpackage;

import android.animation.ValueAnimator;
public final class j5e implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final l5e b;

    public j5e(l5e l5eVar, byte b) {
        this.a = b;
        this.b = l5eVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        l5e l5eVar = this.b;
        switch (b) {
            case 0:
                l5eVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l5eVar.h();
                l5eVar.g();
                return;
            default:
                l5eVar.P = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                l5eVar.h.invalidate();
                return;
        }
    }
}
