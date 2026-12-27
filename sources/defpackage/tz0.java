package defpackage;

import android.animation.ValueAnimator;
public final class tz0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;

    public tz0(Object obj, int i, byte b) {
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
                ((d01) obj).t0(i2, intValue, intValue);
                return;
            case 1:
                b14 b14Var = (b14) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b14Var.d.setTranslationY(floatValue);
                float f = 1.0f - (floatValue / i2);
                b14Var.b0 = f;
                if (i2 > 0 && ((i = b14Var.O) == 2 || i == 3)) {
                    b14Var.d.setAlpha(f);
                }
                b14Var.c();
                return;
            case 2:
                tn9 tn9Var = (tn9) ((w62) obj).d;
                tn9Var.b.put(i2, (Float) valueAnimator.getAnimatedValue());
                tn9Var.d = true;
                tn9Var.a.invalidate();
                return;
            case 3:
                r8b r8bVar = (r8b) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r8bVar.n = floatValue2;
                r8bVar.setAlpha((int) ((1.0f - floatValue2) * i2));
                r8bVar.p = true;
                r8bVar.invalidateSelf();
                return;
            default:
                wf2 wf2Var = (wf2) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (wf2Var.getMessageObject() != null && wf2Var.getMessageObject().i1() == i2) {
                    wf2Var.setSelectedBackgroundProgress(floatValue3);
                    return;
                }
                return;
        }
    }
}
