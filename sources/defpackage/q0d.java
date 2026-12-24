package defpackage;

import android.animation.ValueAnimator;
public final class q0d implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final s0d b;

    public q0d(s0d s0dVar, byte b) {
        this.a = b;
        this.b = s0dVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        s0d s0dVar = this.b;
        switch (b) {
            case 0:
                s0dVar.getClass();
                s0dVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                s0dVar.invalidate();
                s0dVar.U.c();
                return;
            case 1:
                s0dVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s0dVar.invalidate();
                s0dVar.U.c();
                return;
            case 2:
                s0dVar.getClass();
                s0dVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                s0dVar.invalidate();
                s0dVar.U.c();
                return;
            case 3:
                s0dVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                s0dVar.invalidate();
                return;
            case 4:
                s0dVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                s0dVar.invalidate();
                return;
            default:
                s0dVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                s0dVar.invalidate();
                return;
        }
    }
}
