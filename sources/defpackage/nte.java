package defpackage;

import android.animation.ValueAnimator;
public final class nte implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ote b;

    public nte(ote oteVar, byte b) {
        this.a = b;
        this.b = oteVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ote oteVar = this.b;
        switch (b) {
            case 0:
                oteVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oteVar.invalidate();
                return;
            case 1:
                oteVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oteVar.invalidate();
                return;
            case 2:
                oteVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oteVar.invalidate();
                return;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oteVar.s = floatValue;
                oteVar.x = (int) ((oteVar.h * floatValue) + 0.0f);
                oteVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oteVar.w = floatValue2;
                int i = oteVar.r;
                oteVar.y = i + ((int) Math.ceil((oteVar.n - i) * floatValue2));
                oteVar.invalidate();
                return;
        }
    }
}
