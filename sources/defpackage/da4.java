package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;
public final class da4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public da4(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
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
                fa4 fa4Var = (fa4) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i2 = 0; i2 < 3; i2++) {
                    float[] fArr2 = fa4Var.f;
                    float f2 = fArr[i2];
                    if (i2 == i) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    fArr2[i2] = cn.V1(f2, f, floatValue);
                }
                fa4Var.a();
                return;
            case 1:
                g65 g65Var = (g65) obj2;
                int[] iArr = (int[]) obj;
                int round = Math.round(((Float) valueAnimator.getAnimatedValue()).floatValue() * i);
                int i3 = iArr[0];
                if (round != i3) {
                    g65Var.s1.scrollBy(0, round - i3);
                    iArr[0] = round;
                    return;
                }
                return;
            case 2:
                wb6 wb6Var = (wb6) obj2;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wb6Var.p1.a = mr2.f(floatValue2, ((Integer) obj).intValue(), i);
                sb6 sb6Var = wb6Var.G0;
                if (sb6Var != null) {
                    sb6Var.invalidate();
                    return;
                }
                return;
            case 3:
                xc8 xc8Var = (xc8) obj2;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xc8Var.g1.a = mr2.f(floatValue3, ((Integer) obj).intValue(), i);
                gc8 gc8Var = xc8Var.x0;
                if (gc8Var != null) {
                    gc8Var.invalidate();
                    return;
                }
                return;
            default:
                ((cza) obj2).e.F1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((kya) obj).invalidate();
                return;
        }
    }

    public da4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
