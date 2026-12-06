package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.r;
public final class gy0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;

    public gy0(Object obj, int i, byte b) {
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
                ((qy0) obj).s0(i2, intValue, intValue);
                return;
            case 1:
                tw3 tw3Var = (tw3) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tw3Var.d.setTranslationY(floatValue);
                float f = 1.0f - (floatValue / i2);
                tw3Var.V = f;
                if (i2 > 0 && ((i = tw3Var.L) == 2 || i == 3)) {
                    tw3Var.d.setAlpha(f);
                }
                tw3Var.c();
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
                gd9 gd9Var = (gd9) ((e52) obj).d;
                gd9Var.b.put(i2, (Float) valueAnimator.getAnimatedValue());
                gd9Var.d = true;
                gd9Var.a.invalidate();
                return;
            case 4:
                axa axaVar = (axa) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                axaVar.n = floatValue3;
                axaVar.setAlpha((int) ((1.0f - floatValue3) * i2));
                axaVar.p = true;
                axaVar.invalidateSelf();
                return;
            default:
                qd2 qd2Var = (qd2) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (qd2Var.getMessageObject() != null && qd2Var.getMessageObject().f1() == i2) {
                    qd2Var.setSelectedBackgroundProgress(floatValue4);
                    return;
                }
                return;
        }
    }
}
