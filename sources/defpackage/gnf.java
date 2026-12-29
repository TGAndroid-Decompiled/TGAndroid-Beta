package defpackage;

import android.animation.ValueAnimator;
public final class gnf implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hnf b;

    public gnf(hnf hnfVar, byte b) {
        this.a = b;
        this.b = hnfVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hnf hnfVar = this.b;
        switch (b) {
            case 0:
                hnfVar.getClass();
                hnfVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hnfVar.a(hnfVar.V, hnfVar.W);
                return;
            default:
                hnfVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hnfVar.invalidate();
                return;
        }
    }
}
