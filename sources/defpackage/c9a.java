package defpackage;

import android.animation.ValueAnimator;
public final class c9a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final f9a b;

    public c9a(f9a f9aVar, byte b) {
        this.a = b;
        this.b = f9aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        f9a f9aVar = this.b;
        switch (b) {
            case 0:
                f9aVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f9aVar.a0.l0.invalidate();
                return;
            case 1:
                f9aVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f9aVar.a0.l0.invalidate();
                return;
            default:
                f9aVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f9aVar.a0.l0.invalidate();
                return;
        }
    }
}
