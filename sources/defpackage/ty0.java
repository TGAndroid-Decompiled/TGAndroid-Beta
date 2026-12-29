package defpackage;

import android.animation.ValueAnimator;
public final class ty0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;

    public ty0(Object obj, int i, byte b) {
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
                ((dz0) obj).t0(i2, intValue, intValue);
                return;
            case 1:
                ay3 ay3Var = (ay3) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ay3Var.d.setTranslationY(floatValue);
                float f = 1.0f - (floatValue / i2);
                ay3Var.b0 = f;
                if (i2 > 0 && ((i = ay3Var.O) == 2 || i == 3)) {
                    ay3Var.d.setAlpha(f);
                }
                ay3Var.c();
                return;
            case 2:
                hg9 hg9Var = (hg9) ((z42) obj).d;
                hg9Var.b.put(i2, (Float) valueAnimator.getAnimatedValue());
                hg9Var.d = true;
                hg9Var.a.invalidate();
                return;
            case 3:
                kza kzaVar = (kza) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kzaVar.n = floatValue2;
                kzaVar.setAlpha((int) ((1.0f - floatValue2) * i2));
                kzaVar.p = true;
                kzaVar.invalidateSelf();
                return;
            default:
                pd2 pd2Var = (pd2) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (pd2Var.getMessageObject() != null && pd2Var.getMessageObject().j1() == i2) {
                    pd2Var.setSelectedBackgroundProgress(floatValue3);
                    return;
                }
                return;
        }
    }
}
