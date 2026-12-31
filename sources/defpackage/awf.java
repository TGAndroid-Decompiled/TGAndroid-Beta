package defpackage;

import android.animation.ValueAnimator;
public final class awf implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final dwf b;

    public awf(dwf dwfVar, byte b) {
        this.a = b;
        this.b = dwfVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dwf dwfVar = this.b;
        switch (b) {
            case 0:
                dwfVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dwfVar.invalidate();
                return;
            case 1:
                dwfVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                dwfVar.invalidate();
                return;
            case 2:
                dwfVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                dwfVar.invalidate();
                return;
            default:
                dwfVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                dwfVar.invalidate();
                return;
        }
    }
}
