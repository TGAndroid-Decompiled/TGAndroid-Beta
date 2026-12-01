package defpackage;

import android.animation.ValueAnimator;
public final class o5a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final r5a b;

    public o5a(r5a r5aVar, byte b) {
        this.a = b;
        this.b = r5aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        r5a r5aVar = this.b;
        switch (b) {
            case 0:
                r5aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r5aVar.W.i0.invalidate();
                return;
            case 1:
                r5aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r5aVar.W.i0.invalidate();
                return;
            default:
                r5aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r5aVar.W.i0.invalidate();
                return;
        }
    }
}
