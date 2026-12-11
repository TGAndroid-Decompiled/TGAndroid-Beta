package defpackage;

import android.animation.ValueAnimator;
public final class k8a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final n8a b;

    public k8a(n8a n8aVar, byte b) {
        this.a = b;
        this.b = n8aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        n8a n8aVar = this.b;
        switch (b) {
            case 0:
                n8aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n8aVar.W.i0.invalidate();
                return;
            case 1:
                n8aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n8aVar.W.i0.invalidate();
                return;
            default:
                n8aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n8aVar.W.i0.invalidate();
                return;
        }
    }
}
