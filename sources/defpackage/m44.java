package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;
public final class m44 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public m44(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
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
                o44 o44Var = (o44) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i2 = 0; i2 < 3; i2++) {
                    float[] fArr2 = o44Var.f;
                    float f2 = fArr[i2];
                    if (i2 == i) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    fArr2[i2] = pm.V1(f2, f, floatValue);
                }
                o44Var.a();
                return;
            case 1:
                nz4 nz4Var = (nz4) obj2;
                int[] iArr = (int[]) obj;
                int round = Math.round(((Float) valueAnimator.getAnimatedValue()).floatValue() * i);
                int i3 = iArr[0];
                if (round != i3) {
                    nz4Var.q1.scrollBy(0, round - i3);
                    iArr[0] = round;
                    return;
                }
                return;
            case 2:
                j26 j26Var = (j26) obj2;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j26Var.p1.a = en2.f(floatValue2, ((Integer) obj).intValue(), i);
                f26 f26Var = j26Var.G0;
                if (f26Var != null) {
                    f26Var.invalidate();
                    return;
                }
                return;
            case 3:
                g38 g38Var = (g38) obj2;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g38Var.g1.a = en2.f(floatValue3, ((Integer) obj).intValue(), i);
                p28 p28Var = g38Var.x0;
                if (p28Var != null) {
                    p28Var.invalidate();
                    return;
                }
                return;
            default:
                ((ika) obj2).e.F1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((yja) obj).invalidate();
                return;
        }
    }

    public m44(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
