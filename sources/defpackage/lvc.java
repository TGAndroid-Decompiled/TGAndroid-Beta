package defpackage;

import android.animation.ValueAnimator;
public final class lvc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ovc b;

    public lvc(ovc ovcVar, byte b) {
        this.a = b;
        this.b = ovcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ovc ovcVar = this.b;
        switch (b) {
            case 0:
                ovcVar.getClass();
                ovcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ovcVar.invalidate();
                ovcVar.U.c();
                return;
            case 1:
                ovcVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ovcVar.invalidate();
                ovcVar.U.c();
                return;
            case 2:
                ovcVar.getClass();
                ovcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ovcVar.invalidate();
                ovcVar.U.c();
                return;
            case 3:
                ovcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ovcVar.invalidate();
                return;
            case 4:
                ovcVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ovcVar.invalidate();
                return;
            default:
                ovcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ovcVar.invalidate();
                return;
        }
    }
}
