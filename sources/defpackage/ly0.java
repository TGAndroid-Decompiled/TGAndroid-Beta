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
                vw3 vw3Var = (vw3) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vw3Var.d.setTranslationY(floatValue);
                float f = 1.0f - (floatValue / i2);
                vw3Var.V = f;
                if (i2 > 0 && ((i = vw3Var.L) == 2 || i == 3)) {
                    vw3Var.d.setAlpha(f);
                }
                vw3Var.c();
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
                ce9 ce9Var = (ce9) ((e52) obj).d;
                ce9Var.b.put(i2, (Float) valueAnimator.getAnimatedValue());
                ce9Var.d = true;
                ce9Var.a.invalidate();
                return;
            case 4:
                qxa qxaVar = (qxa) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qxaVar.n = floatValue3;
                qxaVar.setAlpha((int) ((1.0f - floatValue3) * i2));
                qxaVar.p = true;
                qxaVar.invalidateSelf();
                return;
            default:
                td2 td2Var = (td2) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (td2Var.getMessageObject() != null && td2Var.getMessageObject().f1() == i2) {
                    td2Var.setSelectedBackgroundProgress(floatValue4);
                    return;
                }
                return;
        }
    }
}
