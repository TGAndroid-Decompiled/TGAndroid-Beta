package defpackage;

import android.animation.ValueAnimator;
public final class u9a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final x9a b;

    public u9a(x9a x9aVar, byte b) {
        this.a = b;
        this.b = x9aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        x9a x9aVar = this.b;
        switch (b) {
            case 0:
                x9aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x9aVar.W.i0.invalidate();
                return;
            case 1:
                x9aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x9aVar.W.i0.invalidate();
                return;
            default:
                x9aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x9aVar.W.i0.invalidate();
                return;
        }
    }
}
