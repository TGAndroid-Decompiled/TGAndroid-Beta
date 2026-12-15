package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;
public final class e64 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public e64(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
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
                g64 g64Var = (g64) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i2 = 0; i2 < 3; i2++) {
                    float[] fArr2 = g64Var.f;
                    float f2 = fArr[i2];
                    if (i2 == i) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    fArr2[i2] = bm.U1(f2, f, floatValue);
                }
                g64Var.a();
                return;
            case 1:
                y05 y05Var = (y05) obj2;
                int[] iArr = (int[]) obj;
                int round = Math.round(((Float) valueAnimator.getAnimatedValue()).floatValue() * i);
                int i3 = iArr[0];
                if (round != i3) {
                    y05Var.q1.scrollBy(0, round - i3);
                    iArr[0] = round;
                    return;
                }
                return;
            case 2:
                j56 j56Var = (j56) obj2;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j56Var.l1.a = hp2.f(floatValue2, ((Integer) obj).intValue(), i);
                f56 f56Var = j56Var.D0;
                if (f56Var != null) {
                    f56Var.invalidate();
                    return;
                }
                return;
            case 3:
                r58 r58Var = (r58) obj2;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r58Var.b1.a = hp2.f(floatValue3, ((Integer) obj).intValue(), i);
                n58 n58Var = r58Var.u0;
                if (n58Var != null) {
                    n58Var.invalidate();
                    return;
                }
                return;
            default:
                ((qqa) obj2).e.U1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((tpa) obj).invalidate();
                return;
        }
    }

    public e64(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
