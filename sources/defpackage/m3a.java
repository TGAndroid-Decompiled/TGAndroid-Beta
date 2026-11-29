package defpackage;

import android.animation.ValueAnimator;
public final class m3a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final p3a b;

    public m3a(p3a p3aVar, byte b) {
        this.a = b;
        this.b = p3aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        p3a p3aVar = this.b;
        switch (b) {
            case 0:
                p3aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p3aVar.W.i0.invalidate();
                return;
            case 1:
                p3aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p3aVar.W.i0.invalidate();
                return;
            default:
                p3aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p3aVar.W.i0.invalidate();
                return;
        }
    }
}
