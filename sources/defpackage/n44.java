package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;
public final class n44 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public n44(gma gmaVar, int i, jla jlaVar) {
        this.a = (byte) 3;
        this.c = gmaVar;
        this.b = i;
        this.d = jlaVar;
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
                p44 p44Var = (p44) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i2 = 0; i2 < 3; i2++) {
                    float[] fArr2 = p44Var.f;
                    float f2 = fArr[i2];
                    if (i2 == i) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    fArr2[i2] = gl.S1(f2, f, floatValue);
                }
                p44Var.a();
                return;
            case 1:
                z16 z16Var = (z16) obj2;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z16Var.A1.a = yn2.f(floatValue2, ((Integer) obj).intValue(), i);
                v16 v16Var = z16Var.S0;
                if (v16Var != null) {
                    v16Var.invalidate();
                    return;
                }
                return;
            case 2:
                l18 l18Var = (l18) obj2;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l18Var.q1.a = yn2.f(floatValue3, ((Integer) obj).intValue(), i);
                h18 h18Var = l18Var.J0;
                if (h18Var != null) {
                    h18Var.invalidate();
                    return;
                }
                return;
            default:
                ((gma) obj2).e.S1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((jla) obj).invalidate();
                return;
        }
    }

    public n44(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.d = serializable;
        this.b = i;
    }
}
