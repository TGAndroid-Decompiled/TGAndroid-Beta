package defpackage;

import android.animation.ValueAnimator;
public final class eja implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hja b;

    public eja(hja hjaVar, byte b) {
        this.a = b;
        this.b = hjaVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hja hjaVar = this.b;
        switch (b) {
            case 0:
                hjaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hjaVar.a0.l0.invalidate();
                return;
            case 1:
                hjaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hjaVar.a0.l0.invalidate();
                return;
            default:
                hjaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hjaVar.a0.l0.invalidate();
                return;
        }
    }
}
