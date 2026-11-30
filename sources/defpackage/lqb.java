package defpackage;

import android.animation.ValueAnimator;
public final class lqb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nqb b;

    public lqb(nqb nqbVar, byte b) {
        this.a = b;
        this.b = nqbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nqb nqbVar = this.b;
        switch (b) {
            case 0:
                nqbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nqbVar.invalidate();
                return;
            case 1:
                nqbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nqbVar.invalidate();
                return;
            case 2:
                nqbVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nqbVar.invalidate();
                return;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nqbVar.s = floatValue;
                nqbVar.x = (int) ((nqbVar.h * floatValue) + 0.0f);
                nqbVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nqbVar.w = floatValue2;
                int i = nqbVar.r;
                nqbVar.y = i + ((int) Math.ceil((nqbVar.n - i) * floatValue2));
                nqbVar.invalidate();
                return;
        }
    }
}
