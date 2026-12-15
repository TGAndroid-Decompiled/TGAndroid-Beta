package defpackage;

import android.animation.ValueAnimator;
public final class uwb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vwb b;

    public uwb(vwb vwbVar, byte b) {
        this.a = b;
        this.b = vwbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vwb vwbVar = this.b;
        switch (b) {
            case 0:
                vwbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vwbVar.invalidate();
                return;
            case 1:
                vwbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vwbVar.invalidate();
                return;
            case 2:
                vwbVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vwbVar.invalidate();
                return;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vwbVar.s = floatValue;
                vwbVar.x = (int) ((vwbVar.h * floatValue) + 0.0f);
                vwbVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vwbVar.w = floatValue2;
                int i = vwbVar.r;
                vwbVar.y = i + ((int) Math.ceil((vwbVar.n - i) * floatValue2));
                vwbVar.invalidate();
                return;
        }
    }
}
