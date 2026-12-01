package defpackage;

import android.animation.ValueAnimator;
public final class rrb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final srb b;

    public rrb(srb srbVar, byte b) {
        this.a = b;
        this.b = srbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        srb srbVar = this.b;
        switch (b) {
            case 0:
                srbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                srbVar.invalidate();
                return;
            case 1:
                srbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                srbVar.invalidate();
                return;
            case 2:
                srbVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                srbVar.invalidate();
                return;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                srbVar.s = floatValue;
                srbVar.x = (int) ((srbVar.h * floatValue) + 0.0f);
                srbVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                srbVar.w = floatValue2;
                int i = srbVar.r;
                srbVar.y = i + ((int) Math.ceil((srbVar.n - i) * floatValue2));
                srbVar.invalidate();
                return;
        }
    }
}
