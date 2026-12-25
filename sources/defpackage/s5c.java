package defpackage;

import android.animation.ValueAnimator;
public final class s5c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final t5c b;

    public s5c(t5c t5cVar, byte b) {
        this.a = b;
        this.b = t5cVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        t5c t5cVar = this.b;
        switch (b) {
            case 0:
                t5cVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t5cVar.invalidate();
                return;
            case 1:
                t5cVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t5cVar.invalidate();
                return;
            case 2:
                t5cVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t5cVar.invalidate();
                return;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t5cVar.s = floatValue;
                t5cVar.x = (int) ((t5cVar.h * floatValue) + 0.0f);
                t5cVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t5cVar.w = floatValue2;
                int i = t5cVar.r;
                t5cVar.y = i + ((int) Math.ceil((t5cVar.n - i) * floatValue2));
                t5cVar.invalidate();
                return;
        }
    }
}
