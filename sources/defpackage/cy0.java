package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.r;
public final class cy0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;

    public cy0(Object obj, int i, byte b) {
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
                ((my0) obj).x0(i2, intValue, intValue);
                return;
            case 1:
                qv3 qv3Var = (qv3) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qv3Var.d.setTranslationY(floatValue);
                float f = i2;
                float f2 = 1.0f - (floatValue / f);
                qv3Var.S = f2;
                if (i2 > 0 && ((i = qv3Var.M) == 2 || i == 3)) {
                    qv3Var.d.setAlpha(f2);
                }
                qv3Var.c(floatValue - f);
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
                x89 x89Var = (x89) ((s42) obj).d;
                x89Var.b.put(i2, (Float) valueAnimator.getAnimatedValue());
                x89Var.d = true;
                x89Var.a.invalidate();
                return;
            case 4:
                isa isaVar = (isa) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                isaVar.n = floatValue3;
                isaVar.setAlpha((int) ((1.0f - floatValue3) * i2));
                isaVar.p = true;
                isaVar.invalidateSelf();
                return;
            default:
                bd2 bd2Var = (bd2) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (bd2Var.getMessageObject() != null && bd2Var.getMessageObject().e1() == i2) {
                    bd2Var.setSelectedBackgroundProgress(floatValue4);
                    return;
                }
                return;
        }
    }
}
