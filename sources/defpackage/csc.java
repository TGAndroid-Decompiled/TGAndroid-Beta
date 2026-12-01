package defpackage;

import android.animation.ValueAnimator;
public final class csc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final esc b;

    public csc(esc escVar, byte b) {
        this.a = b;
        this.b = escVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        esc escVar = this.b;
        switch (b) {
            case 0:
                escVar.getClass();
                escVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                escVar.invalidate();
                escVar.U.c();
                return;
            case 1:
                escVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                escVar.invalidate();
                escVar.U.c();
                return;
            case 2:
                escVar.getClass();
                escVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                escVar.invalidate();
                escVar.U.c();
                return;
            case 3:
                escVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                escVar.invalidate();
                return;
            case 4:
                escVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                escVar.invalidate();
                return;
            default:
                escVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                escVar.invalidate();
                return;
        }
    }
}
