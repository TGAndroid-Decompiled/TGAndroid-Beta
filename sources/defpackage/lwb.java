package defpackage;

import android.animation.ValueAnimator;
public final class lwb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final mwb b;

    public lwb(mwb mwbVar, byte b) {
        this.a = b;
        this.b = mwbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mwb mwbVar = this.b;
        switch (b) {
            case 0:
                mwbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mwbVar.invalidate();
                return;
            case 1:
                mwbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mwbVar.invalidate();
                return;
            case 2:
                mwbVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mwbVar.invalidate();
                return;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mwbVar.s = floatValue;
                mwbVar.x = (int) ((mwbVar.h * floatValue) + 0.0f);
                mwbVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mwbVar.w = floatValue2;
                int i = mwbVar.r;
                mwbVar.y = i + ((int) Math.ceil((mwbVar.n - i) * floatValue2));
                mwbVar.invalidate();
                return;
        }
    }
}
