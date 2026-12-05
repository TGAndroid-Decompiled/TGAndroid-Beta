package defpackage;

import android.animation.ValueAnimator;
public final class m7a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final p7a b;

    public m7a(p7a p7aVar, byte b) {
        this.a = b;
        this.b = p7aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        p7a p7aVar = this.b;
        switch (b) {
            case 0:
                p7aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p7aVar.W.i0.invalidate();
                return;
            case 1:
                p7aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p7aVar.W.i0.invalidate();
                return;
            default:
                p7aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p7aVar.W.i0.invalidate();
                return;
        }
    }
}
