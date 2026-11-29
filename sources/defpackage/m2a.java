package defpackage;

import android.animation.ValueAnimator;
public final class m2a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final g4a b;
    public final boolean c;

    public m2a(g4a g4aVar, boolean z, byte b) {
        this.a = b;
        this.b = g4aVar;
        this.c = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boolean z = this.c;
        g4a g4aVar = this.b;
        switch (b) {
            case 0:
                d3a d3aVar = g4aVar.i0;
                t2a t2aVar = g4aVar.j0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue = 1.0f - floatValue;
                }
                float f = 1.0f - floatValue;
                d3aVar.setAlpha(f);
                d3aVar.setTranslationY(hm.L(8.0f) * floatValue);
                t2aVar.setAlpha(floatValue);
                t2aVar.setTranslationY(hm.L(8.0f) * f);
                g4aVar.k0.setAlpha(t2aVar.getAlpha() * floatValue);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!z) {
                    floatValue2 = 1.0f - floatValue2;
                }
                g4aVar.k0.setAlpha(g4aVar.j0.getAlpha() * floatValue2);
                return;
        }
    }
}
