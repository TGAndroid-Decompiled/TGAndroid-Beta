package defpackage;

import android.animation.ValueAnimator;
public final class e6a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final h6a b;

    public e6a(h6a h6aVar, byte b) {
        this.a = b;
        this.b = h6aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        h6a h6aVar = this.b;
        switch (b) {
            case 0:
                h6aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h6aVar.W.i0.invalidate();
                return;
            case 1:
                h6aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h6aVar.W.i0.invalidate();
                return;
            default:
                h6aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h6aVar.W.i0.invalidate();
                return;
        }
    }
}
