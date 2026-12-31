package defpackage;

import android.animation.ValueAnimator;
public final class iy0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;

    public iy0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ((sy0) obj).s0(i2, intValue, intValue);
                return;
            case 1:
                jw3 jw3Var = (jw3) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jw3Var.d.setTranslationY(floatValue);
                float f = 1.0f - (floatValue / i2);
                jw3Var.b0 = f;
                if (i2 > 0 && ((i = jw3Var.O) == 2 || i == 3)) {
                    jw3Var.d.setAlpha(f);
                }
                jw3Var.c();
                return;
            case 2:
                wa9 wa9Var = (wa9) ((v32) obj).d;
                wa9Var.b.put(i2, (Float) valueAnimator.getAnimatedValue());
                wa9Var.d = true;
                wa9Var.a.invalidate();
                return;
            case 3:
                ssa ssaVar = (ssa) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ssaVar.n = floatValue2;
                ssaVar.setAlpha((int) ((1.0f - floatValue2) * i2));
                ssaVar.p = true;
                ssaVar.invalidateSelf();
                return;
            default:
                hc2 hc2Var = (hc2) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (hc2Var.getMessageObject() != null && hc2Var.getMessageObject().j1() == i2) {
                    hc2Var.setSelectedBackgroundProgress(floatValue3);
                    return;
                }
                return;
        }
    }
}
