package defpackage;

import android.animation.ValueAnimator;
public final class d6a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final g6a b;

    public d6a(g6a g6aVar, byte b) {
        this.a = b;
        this.b = g6aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        g6a g6aVar = this.b;
        switch (b) {
            case 0:
                g6aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g6aVar.W.i0.invalidate();
                return;
            case 1:
                g6aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g6aVar.W.i0.invalidate();
                return;
            default:
                g6aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g6aVar.W.i0.invalidate();
                return;
        }
    }
}
