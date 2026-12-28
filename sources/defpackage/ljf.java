package defpackage;

import android.animation.ValueAnimator;
public final class ljf implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final mjf b;

    public ljf(mjf mjfVar, byte b) {
        this.a = b;
        this.b = mjfVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mjf mjfVar = this.b;
        switch (b) {
            case 0:
                mjfVar.getClass();
                mjfVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mjfVar.a(mjfVar.V, mjfVar.W);
                return;
            default:
                mjfVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mjfVar.invalidate();
                return;
        }
    }
}
