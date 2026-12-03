package defpackage;

import android.animation.ValueAnimator;
public final class ctc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ftc b;

    public ctc(ftc ftcVar, byte b) {
        this.a = b;
        this.b = ftcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ftc ftcVar = this.b;
        switch (b) {
            case 0:
                ftcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ftcVar.invalidate();
                return;
            case 1:
                ftcVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ftcVar.invalidate();
                return;
            case 2:
                ftcVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ftcVar.invalidate();
                return;
            default:
                ftcVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ftcVar.invalidate();
                return;
        }
    }
}
