package defpackage;

import android.animation.ValueAnimator;
public final class asc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final csc b;

    public asc(csc cscVar, byte b) {
        this.a = b;
        this.b = cscVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        csc cscVar = this.b;
        switch (b) {
            case 0:
                cscVar.getClass();
                cscVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                cscVar.invalidate();
                cscVar.U.c();
                return;
            case 1:
                cscVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cscVar.invalidate();
                cscVar.U.c();
                return;
            case 2:
                cscVar.getClass();
                cscVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                cscVar.invalidate();
                cscVar.U.c();
                return;
            case 3:
                cscVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                cscVar.invalidate();
                return;
            case 4:
                cscVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                cscVar.invalidate();
                return;
            default:
                cscVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                cscVar.invalidate();
                return;
        }
    }
}
