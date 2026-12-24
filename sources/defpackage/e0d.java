package defpackage;

import android.animation.ValueAnimator;
public final class e0d implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final f0d b;

    public e0d(f0d f0dVar, byte b) {
        this.a = b;
        this.b = f0dVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        f0d f0dVar = this.b;
        switch (b) {
            case 0:
                f0dVar.getClass();
                f0dVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f0dVar.a(f0dVar.S, f0dVar.T);
                return;
            default:
                f0dVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f0dVar.invalidate();
                return;
        }
    }
}
