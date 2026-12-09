package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.r;
public final class ly0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;

    public ly0(Object obj, int i, byte b) {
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
                ((vy0) obj).s0(i2, intValue, intValue);
                return;
            case 1:
                xw3 xw3Var = (xw3) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xw3Var.d.setTranslationY(floatValue);
                float f = 1.0f - (floatValue / i2);
                xw3Var.V = f;
                if (i2 > 0 && ((i = xw3Var.L) == 2 || i == 3)) {
                    xw3Var.d.setAlpha(f);
                }
                xw3Var.c();
                return;
            case 2:
                r rVar = (r) obj;
                if (i2 == rVar.v0) {
                    float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    if (floatValue2 >= 0.5f) {
                        floatValue2 -= 1.0f;
                    }
                    rVar.y.setRotationY(floatValue2 * 180.0f);
                    return;
                }
                return;
            case 3:
                le9 le9Var = (le9) ((i52) obj).d;
                le9Var.b.put(i2, (Float) valueAnimator.getAnimatedValue());
                le9Var.d = true;
                le9Var.a.invalidate();
                return;
            case 4:
                wxa wxaVar = (wxa) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wxaVar.n = floatValue3;
                wxaVar.setAlpha((int) ((1.0f - floatValue3) * i2));
                wxaVar.p = true;
                wxaVar.invalidateSelf();
                return;
            default:
                vd2 vd2Var = (vd2) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (vd2Var.getMessageObject() != null && vd2Var.getMessageObject().f1() == i2) {
                    vd2Var.setSelectedBackgroundProgress(floatValue4);
                    return;
                }
                return;
        }
    }
}
