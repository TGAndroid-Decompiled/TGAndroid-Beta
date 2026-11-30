package defpackage;

import android.animation.ValueAnimator;
public final class e3a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final h3a b;

    public e3a(h3a h3aVar, byte b) {
        this.a = b;
        this.b = h3aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        h3a h3aVar = this.b;
        switch (b) {
            case 0:
                h3aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h3aVar.W.i0.invalidate();
                return;
            case 1:
                h3aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h3aVar.W.i0.invalidate();
                return;
            default:
                h3aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h3aVar.W.i0.invalidate();
                return;
        }
    }
}
