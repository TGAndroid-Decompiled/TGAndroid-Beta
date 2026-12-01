package defpackage;

import android.animation.ValueAnimator;
public final class orb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final prb b;

    public orb(prb prbVar, byte b) {
        this.a = b;
        this.b = prbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        prb prbVar = this.b;
        switch (b) {
            case 0:
                prbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                prbVar.invalidate();
                return;
            case 1:
                prbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                prbVar.invalidate();
                return;
            case 2:
                prbVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                prbVar.invalidate();
                return;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                prbVar.s = floatValue;
                prbVar.x = (int) ((prbVar.h * floatValue) + 0.0f);
                prbVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                prbVar.w = floatValue2;
                int i = prbVar.r;
                prbVar.y = i + ((int) Math.ceil((prbVar.n - i) * floatValue2));
                prbVar.invalidate();
                return;
        }
    }
}
