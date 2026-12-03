package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.r;
public final class by0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;

    public by0(Object obj, int i, byte b) {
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
                ((ly0) obj).s0(i2, intValue, intValue);
                return;
            case 1:
                ow3 ow3Var = (ow3) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ow3Var.d.setTranslationY(floatValue);
                float f = 1.0f - (floatValue / i2);
                ow3Var.V = f;
                if (i2 > 0 && ((i = ow3Var.L) == 2 || i == 3)) {
                    ow3Var.d.setAlpha(f);
                }
                ow3Var.c();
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
                qb9 qb9Var = (qb9) ((a52) obj).d;
                qb9Var.b.put(i2, (Float) valueAnimator.getAnimatedValue());
                qb9Var.d = true;
                qb9Var.a.invalidate();
                return;
            case 4:
                fva fvaVar = (fva) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fvaVar.n = floatValue3;
                fvaVar.setAlpha((int) ((1.0f - floatValue3) * i2));
                fvaVar.p = true;
                fvaVar.invalidateSelf();
                return;
            default:
                md2 md2Var = (md2) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (md2Var.getMessageObject() != null && md2Var.getMessageObject().f1() == i2) {
                    md2Var.setSelectedBackgroundProgress(floatValue4);
                    return;
                }
                return;
        }
    }
}
