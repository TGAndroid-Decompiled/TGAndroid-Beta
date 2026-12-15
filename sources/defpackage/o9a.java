package defpackage;

import android.animation.ValueAnimator;
public final class o9a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final r9a b;

    public o9a(r9a r9aVar, byte b) {
        this.a = b;
        this.b = r9aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        r9a r9aVar = this.b;
        switch (b) {
            case 0:
                r9aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r9aVar.W.i0.invalidate();
                return;
            case 1:
                r9aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r9aVar.W.i0.invalidate();
                return;
            default:
                r9aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r9aVar.W.i0.invalidate();
                return;
        }
    }
}
