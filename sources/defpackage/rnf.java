package defpackage;

import android.animation.ValueAnimator;
public final class rnf implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final tnf b;

    public rnf(tnf tnfVar, byte b) {
        this.a = b;
        this.b = tnfVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tnf tnfVar = this.b;
        switch (b) {
            case 0:
                tnfVar.getClass();
                tnfVar.L = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                tnfVar.invalidate();
                tnfVar.a0.c();
                return;
            case 1:
                tnfVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tnfVar.invalidate();
                tnfVar.a0.c();
                return;
            case 2:
                tnfVar.getClass();
                tnfVar.L = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                tnfVar.invalidate();
                tnfVar.a0.c();
                return;
            case 3:
                tnfVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                tnfVar.invalidate();
                return;
            case 4:
                tnfVar.J = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                tnfVar.invalidate();
                return;
            default:
                tnfVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                tnfVar.invalidate();
                return;
        }
    }
}
