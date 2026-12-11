package defpackage;

import android.animation.ValueAnimator;
public final class jvc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final mvc b;

    public jvc(mvc mvcVar, byte b) {
        this.a = b;
        this.b = mvcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mvc mvcVar = this.b;
        switch (b) {
            case 0:
                mvcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mvcVar.invalidate();
                return;
            case 1:
                mvcVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                mvcVar.invalidate();
                return;
            case 2:
                mvcVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                mvcVar.invalidate();
                return;
            default:
                mvcVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                mvcVar.invalidate();
                return;
        }
    }
}
