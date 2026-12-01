package defpackage;

import android.animation.ValueAnimator;
public final class k5a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final n5a b;

    public k5a(n5a n5aVar, byte b) {
        this.a = b;
        this.b = n5aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        n5a n5aVar = this.b;
        switch (b) {
            case 0:
                n5aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n5aVar.W.i0.invalidate();
                return;
            case 1:
                n5aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n5aVar.W.i0.invalidate();
                return;
            default:
                n5aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n5aVar.W.i0.invalidate();
                return;
        }
    }
}
