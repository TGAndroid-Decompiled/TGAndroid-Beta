package defpackage;

import android.animation.ValueAnimator;
public final class lke implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final mke b;

    public lke(mke mkeVar, byte b) {
        this.a = b;
        this.b = mkeVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mke mkeVar = this.b;
        switch (b) {
            case 0:
                mkeVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mkeVar.invalidate();
                return;
            case 1:
                mkeVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mkeVar.invalidate();
                return;
            case 2:
                mkeVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mkeVar.invalidate();
                return;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mkeVar.s = floatValue;
                mkeVar.x = (int) ((mkeVar.h * floatValue) + 0.0f);
                mkeVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mkeVar.w = floatValue2;
                int i = mkeVar.r;
                mkeVar.y = i + ((int) Math.ceil((mkeVar.n - i) * floatValue2));
                mkeVar.invalidate();
                return;
        }
    }
}
