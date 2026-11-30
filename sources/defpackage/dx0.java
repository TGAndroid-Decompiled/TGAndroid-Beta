package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.r;
public final class dx0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;

    public dx0(Object obj, int i, byte b) {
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
                ((nx0) obj).x0(i2, intValue, intValue);
                return;
            case 1:
                su3 su3Var = (su3) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                su3Var.d.setTranslationY(floatValue);
                float f = i2;
                float f2 = 1.0f - (floatValue / f);
                su3Var.S = f2;
                if (i2 > 0 && ((i = su3Var.M) == 2 || i == 3)) {
                    su3Var.d.setAlpha(f2);
                }
                su3Var.c(floatValue - f);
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
                q89 q89Var = (q89) ((w32) obj).d;
                q89Var.b.put(i2, (Float) valueAnimator.getAnimatedValue());
                q89Var.d = true;
                q89Var.a.invalidate();
                return;
            case 4:
                zra zraVar = (zra) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zraVar.n = floatValue3;
                zraVar.setAlpha((int) ((1.0f - floatValue3) * i2));
                zraVar.p = true;
                zraVar.invalidateSelf();
                return;
            default:
                ec2 ec2Var = (ec2) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (ec2Var.getMessageObject() != null && ec2Var.getMessageObject().e1() == i2) {
                    ec2Var.setSelectedBackgroundProgress(floatValue4);
                    return;
                }
                return;
        }
    }
}
