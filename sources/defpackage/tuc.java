package defpackage;

import android.animation.ValueAnimator;
public final class tuc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vuc b;

    public tuc(vuc vucVar, byte b) {
        this.a = b;
        this.b = vucVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vuc vucVar = this.b;
        switch (b) {
            case 0:
                vucVar.getClass();
                vucVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                vucVar.invalidate();
                vucVar.U.c();
                return;
            case 1:
                vucVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vucVar.invalidate();
                vucVar.U.c();
                return;
            case 2:
                vucVar.getClass();
                vucVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                vucVar.invalidate();
                vucVar.U.c();
                return;
            case 3:
                vucVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                vucVar.invalidate();
                return;
            case 4:
                vucVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                vucVar.invalidate();
                return;
            default:
                vucVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                vucVar.invalidate();
                return;
        }
    }
}
