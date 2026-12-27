package defpackage;

import android.animation.ValueAnimator;
public final class kte implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final mte b;

    public kte(mte mteVar, byte b) {
        this.a = b;
        this.b = mteVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mte mteVar = this.b;
        switch (b) {
            case 0:
                mteVar.getClass();
                mteVar.L = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                mteVar.invalidate();
                mteVar.a0.c();
                return;
            case 1:
                mteVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mteVar.invalidate();
                mteVar.a0.c();
                return;
            case 2:
                mteVar.getClass();
                mteVar.L = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                mteVar.invalidate();
                mteVar.a0.c();
                return;
            case 3:
                mteVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                mteVar.invalidate();
                return;
            case 4:
                mteVar.J = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                mteVar.invalidate();
                return;
            default:
                mteVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                mteVar.invalidate();
                return;
        }
    }
}
