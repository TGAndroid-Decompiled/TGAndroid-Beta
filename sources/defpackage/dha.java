package defpackage;

import android.animation.ValueAnimator;
public final class dha implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xia b;
    public final boolean c;

    public dha(xia xiaVar, boolean z, byte b) {
        this.a = b;
        this.b = xiaVar;
        this.c = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boolean z = this.c;
        xia xiaVar = this.b;
        switch (b) {
            case 0:
                uha uhaVar = xiaVar.l0;
                kha khaVar = xiaVar.m0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue = 1.0f - floatValue;
                }
                float f = 1.0f - floatValue;
                uhaVar.setAlpha(f);
                uhaVar.setTranslationY(cn.M(8.0f) * floatValue);
                khaVar.setAlpha(floatValue);
                khaVar.setTranslationY(cn.M(8.0f) * f);
                xiaVar.n0.setAlpha(khaVar.getAlpha() * floatValue);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue2 = 1.0f - floatValue2;
                }
                xiaVar.n0.setAlpha(xiaVar.m0.getAlpha() * floatValue2);
                return;
        }
    }
}
