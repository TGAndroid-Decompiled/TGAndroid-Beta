package defpackage;

import android.animation.ValueAnimator;
public final class msb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nsb b;

    public msb(nsb nsbVar, byte b) {
        this.a = b;
        this.b = nsbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nsb nsbVar = this.b;
        switch (b) {
            case 0:
                nsbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nsbVar.invalidate();
                return;
            case 1:
                nsbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nsbVar.invalidate();
                return;
            case 2:
                nsbVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nsbVar.invalidate();
                return;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nsbVar.s = floatValue;
                nsbVar.x = (int) ((nsbVar.h * floatValue) + 0.0f);
                nsbVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nsbVar.w = floatValue2;
                int i = nsbVar.r;
                nsbVar.y = i + ((int) Math.ceil((nsbVar.n - i) * floatValue2));
                nsbVar.invalidate();
                return;
        }
    }
}
