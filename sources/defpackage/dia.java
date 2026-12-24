package defpackage;

import android.animation.ValueAnimator;
public final class dia implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xja b;
    public final boolean c;

    public dia(xja xjaVar, boolean z, byte b) {
        this.a = b;
        this.b = xjaVar;
        this.c = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boolean z = this.c;
        xja xjaVar = this.b;
        switch (b) {
            case 0:
                via viaVar = xjaVar.l0;
                kia kiaVar = xjaVar.m0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue = 1.0f - floatValue;
                }
                float f = 1.0f - floatValue;
                viaVar.setAlpha(f);
                viaVar.setTranslationY(cn.M(8.0f) * floatValue);
                kiaVar.setAlpha(floatValue);
                kiaVar.setTranslationY(cn.M(8.0f) * f);
                xjaVar.n0.setAlpha(kiaVar.getAlpha() * floatValue);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue2 = 1.0f - floatValue2;
                }
                xjaVar.n0.setAlpha(xjaVar.m0.getAlpha() * floatValue2);
                return;
        }
    }
}
