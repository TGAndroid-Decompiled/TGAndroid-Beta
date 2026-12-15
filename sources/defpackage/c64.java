package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;
public final class c64 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public c64(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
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
                e64 e64Var = (e64) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i2 = 0; i2 < 3; i2++) {
                    float[] fArr2 = e64Var.f;
                    float f2 = fArr[i2];
                    if (i2 == i) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    fArr2[i2] = bm.U1(f2, f, floatValue);
                }
                e64Var.a();
                return;
            case 1:
                w05 w05Var = (w05) obj2;
                int[] iArr = (int[]) obj;
                int round = Math.round(((Float) valueAnimator.getAnimatedValue()).floatValue() * i);
                int i3 = iArr[0];
                if (round != i3) {
                    w05Var.q1.scrollBy(0, round - i3);
                    iArr[0] = round;
                    return;
                }
                return;
            case 2:
                h56 h56Var = (h56) obj2;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h56Var.l1.a = hp2.f(floatValue2, ((Integer) obj).intValue(), i);
                d56 d56Var = h56Var.D0;
                if (d56Var != null) {
                    d56Var.invalidate();
                    return;
                }
                return;
            case 3:
                o58 o58Var = (o58) obj2;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o58Var.b1.a = hp2.f(floatValue3, ((Integer) obj).intValue(), i);
                k58 k58Var = o58Var.u0;
                if (k58Var != null) {
                    k58Var.invalidate();
                    return;
                }
                return;
            default:
                ((nqa) obj2).e.U1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((qpa) obj).invalidate();
                return;
        }
    }

    public c64(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
