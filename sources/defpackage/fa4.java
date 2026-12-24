package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;
public final class fa4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public fa4(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.d = serializable;
        this.b = i;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        Object obj = this.d;
        int i = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ha4 ha4Var = (ha4) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i2 = 0; i2 < 3; i2++) {
                    float[] fArr2 = ha4Var.f;
                    float f2 = fArr[i2];
                    if (i2 == i) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    fArr2[i2] = cn.V1(f2, f, floatValue);
                }
                ha4Var.a();
                return;
            case 1:
                j65 j65Var = (j65) obj2;
                int[] iArr = (int[]) obj;
                int round = Math.round(((Float) valueAnimator.getAnimatedValue()).floatValue() * i);
                int i3 = iArr[0];
                if (round != i3) {
                    j65Var.t1.scrollBy(0, round - i3);
                    iArr[0] = round;
                    return;
                }
                return;
            case 2:
                zb6 zb6Var = (zb6) obj2;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zb6Var.p1.a = or2.f(floatValue2, ((Integer) obj).intValue(), i);
                vb6 vb6Var = zb6Var.G0;
                if (vb6Var != null) {
                    vb6Var.invalidate();
                    return;
                }
                return;
            case 3:
                xd8 xd8Var = (xd8) obj2;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xd8Var.g1.a = or2.f(floatValue3, ((Integer) obj).intValue(), i);
                gd8 gd8Var = xd8Var.x0;
                if (gd8Var != null) {
                    gd8Var.invalidate();
                    return;
                }
                return;
            default:
                ((c0b) obj2).e.F1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((kza) obj).invalidate();
                return;
        }
    }

    public fa4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
