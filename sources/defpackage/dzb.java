package defpackage;

import android.animation.ValueAnimator;
public final class dzb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ezb b;

    public dzb(ezb ezbVar, byte b) {
        this.a = b;
        this.b = ezbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ezb ezbVar = this.b;
        switch (b) {
            case 0:
                ezbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ezbVar.invalidate();
                return;
            case 1:
                ezbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ezbVar.invalidate();
                return;
            case 2:
                ezbVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ezbVar.invalidate();
                return;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ezbVar.s = floatValue;
                ezbVar.x = (int) ((ezbVar.h * floatValue) + 0.0f);
                ezbVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ezbVar.w = floatValue2;
                int i = ezbVar.r;
                ezbVar.y = i + ((int) Math.ceil((ezbVar.n - i) * floatValue2));
                ezbVar.invalidate();
                return;
        }
    }
}
