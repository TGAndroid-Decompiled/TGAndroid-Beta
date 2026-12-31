package defpackage;

import android.animation.ValueAnimator;
public final class uvf implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wvf b;

    public uvf(wvf wvfVar, byte b) {
        this.a = b;
        this.b = wvfVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wvf wvfVar = this.b;
        switch (b) {
            case 0:
                wvfVar.getClass();
                wvfVar.L = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                wvfVar.invalidate();
                wvfVar.a0.c();
                return;
            case 1:
                wvfVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wvfVar.invalidate();
                wvfVar.a0.c();
                return;
            case 2:
                wvfVar.getClass();
                wvfVar.L = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                wvfVar.invalidate();
                wvfVar.a0.c();
                return;
            case 3:
                wvfVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                wvfVar.invalidate();
                return;
            case 4:
                wvfVar.J = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                wvfVar.invalidate();
                return;
            default:
                wvfVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                wvfVar.invalidate();
                return;
        }
    }
}
