package defpackage;

import android.animation.ValueAnimator;
public final class s7d implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final u7d b;

    public s7d(u7d u7dVar, byte b) {
        this.a = b;
        this.b = u7dVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u7d u7dVar = this.b;
        switch (b) {
            case 0:
                u7dVar.getClass();
                u7dVar.L = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                u7dVar.invalidate();
                u7dVar.a0.c();
                return;
            case 1:
                u7dVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u7dVar.invalidate();
                u7dVar.a0.c();
                return;
            case 2:
                u7dVar.getClass();
                u7dVar.L = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                u7dVar.invalidate();
                u7dVar.a0.c();
                return;
            case 3:
                u7dVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                u7dVar.invalidate();
                return;
            case 4:
                u7dVar.J = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                u7dVar.invalidate();
                return;
            default:
                u7dVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                u7dVar.invalidate();
                return;
        }
    }
}
