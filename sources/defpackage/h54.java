package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;
public final class h54 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public h54(vma vmaVar, int i, yla ylaVar) {
        this.a = (byte) 3;
        this.c = vmaVar;
        this.b = i;
        this.d = ylaVar;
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
                j54 j54Var = (j54) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i2 = 0; i2 < 3; i2++) {
                    float[] fArr2 = j54Var.f;
                    float f2 = fArr[i2];
                    if (i2 == i) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    fArr2[i2] = ol.S1(f2, f, floatValue);
                }
                j54Var.a();
                return;
            case 1:
                t26 t26Var = (t26) obj2;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t26Var.E1.a = lo2.f(floatValue2, ((Integer) obj).intValue(), i);
                p26 p26Var = t26Var.W0;
                if (p26Var != null) {
                    p26Var.invalidate();
                    return;
                }
                return;
            case 2:
                c28 c28Var = (c28) obj2;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c28Var.u1.a = lo2.f(floatValue3, ((Integer) obj).intValue(), i);
                y18 y18Var = c28Var.N0;
                if (y18Var != null) {
                    y18Var.invalidate();
                    return;
                }
                return;
            default:
                ((vma) obj2).e.S1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((yla) obj).invalidate();
                return;
        }
    }

    public h54(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.d = serializable;
        this.b = i;
    }
}
