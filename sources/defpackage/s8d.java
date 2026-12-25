package defpackage;

import android.animation.ValueAnimator;
public final class s8d implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final u8d b;

    public s8d(u8d u8dVar, byte b) {
        this.a = b;
        this.b = u8dVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u8d u8dVar = this.b;
        switch (b) {
            case 0:
                u8dVar.getClass();
                u8dVar.L = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                u8dVar.invalidate();
                u8dVar.a0.c();
                return;
            case 1:
                u8dVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u8dVar.invalidate();
                u8dVar.a0.c();
                return;
            case 2:
                u8dVar.getClass();
                u8dVar.L = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                u8dVar.invalidate();
                u8dVar.a0.c();
                return;
            case 3:
                u8dVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                u8dVar.invalidate();
                return;
            case 4:
                u8dVar.J = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                u8dVar.invalidate();
                return;
            default:
                u8dVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                u8dVar.invalidate();
                return;
        }
    }
}
