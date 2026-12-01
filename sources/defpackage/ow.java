package defpackage;

import android.animation.ValueAnimator;
public final class ow implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rw b;

    public ow(rw rwVar, byte b) {
        this.a = b;
        this.b = rwVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rw rwVar = this.b;
        switch (b) {
            case 0:
                rwVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rwVar.c.invalidate();
                rwVar.u();
                rwVar.r();
                return;
            case 1:
                rwVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rwVar.A();
                rwVar.u();
                rwVar.r();
                return;
            default:
                rwVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!rwVar.n) {
                    rwVar.A();
                }
                rwVar.u();
                rwVar.r();
                return;
        }
    }
}
