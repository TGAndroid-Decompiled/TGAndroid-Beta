package defpackage;

import android.animation.ValueAnimator;
public final class lsb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final msb b;

    public lsb(msb msbVar, byte b) {
        this.a = b;
        this.b = msbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        msb msbVar = this.b;
        switch (b) {
            case 0:
                msbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                msbVar.invalidate();
                return;
            case 1:
                msbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                msbVar.invalidate();
                return;
            case 2:
                msbVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                msbVar.invalidate();
                return;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                msbVar.s = floatValue;
                msbVar.x = (int) ((msbVar.h * floatValue) + 0.0f);
                msbVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                msbVar.w = floatValue2;
                int i = msbVar.r;
                msbVar.y = i + ((int) Math.ceil((msbVar.n - i) * floatValue2));
                msbVar.invalidate();
                return;
        }
    }
}
