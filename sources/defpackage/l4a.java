package defpackage;

import android.animation.ValueAnimator;
public final class l4a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final o4a b;

    public l4a(o4a o4aVar, byte b) {
        this.a = b;
        this.b = o4aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        o4a o4aVar = this.b;
        switch (b) {
            case 0:
                o4aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o4aVar.W.i0.invalidate();
                return;
            case 1:
                o4aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o4aVar.W.i0.invalidate();
                return;
            default:
                o4aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o4aVar.W.i0.invalidate();
                return;
        }
    }
}
