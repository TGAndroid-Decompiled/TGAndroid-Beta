package defpackage;

import android.animation.ValueAnimator;
public final class s9a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final v9a b;

    public s9a(v9a v9aVar, byte b) {
        this.a = b;
        this.b = v9aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        v9a v9aVar = this.b;
        switch (b) {
            case 0:
                v9aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v9aVar.W.i0.invalidate();
                return;
            case 1:
                v9aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v9aVar.W.i0.invalidate();
                return;
            default:
                v9aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v9aVar.W.i0.invalidate();
                return;
        }
    }
}
