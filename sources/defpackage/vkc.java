package defpackage;

import android.animation.ValueAnimator;
public final class vkc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xkc b;

    public vkc(xkc xkcVar, byte b) {
        this.a = b;
        this.b = xkcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xkc xkcVar = this.b;
        switch (b) {
            case 0:
                xkcVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xkcVar.h();
                xkcVar.g();
                return;
            default:
                xkcVar.P = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                xkcVar.h.invalidate();
                return;
        }
    }
}
