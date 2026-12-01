package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.r;
public final class ox0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;

    public ox0(Object obj, int i, byte b) {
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
                ((yx0) obj).s0(i2, intValue, intValue);
                return;
            case 1:
                tv3 tv3Var = (tv3) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tv3Var.d.setTranslationY(floatValue);
                float f = 1.0f - (floatValue / i2);
                tv3Var.V = f;
                if (i2 > 0 && ((i = tv3Var.L) == 2 || i == 3)) {
                    tv3Var.d.setAlpha(f);
                }
                tv3Var.c();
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
                ya9 ya9Var = (ya9) ((m42) obj).d;
                ya9Var.b.put(i2, (Float) valueAnimator.getAnimatedValue());
                ya9Var.d = true;
                ya9Var.a.invalidate();
                return;
            case 4:
                mua muaVar = (mua) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                muaVar.n = floatValue3;
                muaVar.setAlpha((int) ((1.0f - floatValue3) * i2));
                muaVar.p = true;
                muaVar.invalidateSelf();
                return;
            default:
                yc2 yc2Var = (yc2) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (yc2Var.getMessageObject() != null && yc2Var.getMessageObject().e1() == i2) {
                    yc2Var.setSelectedBackgroundProgress(floatValue4);
                    return;
                }
                return;
        }
    }
}
