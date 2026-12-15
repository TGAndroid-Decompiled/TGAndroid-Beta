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
                mx3 mx3Var = (mx3) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mx3Var.d.setTranslationY(floatValue);
                float f = 1.0f - (floatValue / i2);
                mx3Var.V = f;
                if (i2 > 0 && ((i = mx3Var.L) == 2 || i == 3)) {
                    mx3Var.d.setAlpha(f);
                }
                mx3Var.c();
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
                if9 if9Var = (if9) ((e52) obj).d;
                if9Var.b.put(i2, (Float) valueAnimator.getAnimatedValue());
                if9Var.d = true;
                if9Var.a.invalidate();
                return;
            case 4:
                dza dzaVar = (dza) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dzaVar.n = floatValue3;
                dzaVar.setAlpha((int) ((1.0f - floatValue3) * i2));
                dzaVar.p = true;
                dzaVar.invalidateSelf();
                return;
            default:
                yd2 yd2Var = (yd2) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (yd2Var.getMessageObject() != null && yd2Var.getMessageObject().f1() == i2) {
                    yd2Var.setSelectedBackgroundProgress(floatValue4);
                    return;
                }
                return;
        }
    }
}
