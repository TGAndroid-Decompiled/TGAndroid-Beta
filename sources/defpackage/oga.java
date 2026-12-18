package defpackage;

import android.animation.ValueAnimator;
public final class oga implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final iia b;
    public final boolean c;

    public oga(iia iiaVar, boolean z, byte b) {
        this.a = b;
        this.b = iiaVar;
        this.c = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boolean z = this.c;
        iia iiaVar = this.b;
        switch (b) {
            case 0:
                fha fhaVar = iiaVar.l0;
                vga vgaVar = iiaVar.m0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue = 1.0f - floatValue;
                }
                float f = 1.0f - floatValue;
                fhaVar.setAlpha(f);
                fhaVar.setTranslationY(cm.M(8.0f) * floatValue);
                vgaVar.setAlpha(floatValue);
                vgaVar.setTranslationY(cm.M(8.0f) * f);
                iiaVar.n0.setAlpha(vgaVar.getAlpha() * floatValue);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue2 = 1.0f - floatValue2;
                }
                iiaVar.n0.setAlpha(iiaVar.m0.getAlpha() * floatValue2);
                return;
        }
    }
}
