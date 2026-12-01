package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;
public final class m44 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public m44(dma dmaVar, int i, gla glaVar) {
        this.a = (byte) 3;
        this.c = dmaVar;
        this.b = i;
        this.d = glaVar;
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
                    fArr2[i2] = gl.S1(f2, f, floatValue);
                }
                o44Var.a();
                return;
            case 1:
                y16 y16Var = (y16) obj2;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y16Var.A1.a = yn2.f(floatValue2, ((Integer) obj).intValue(), i);
                u16 u16Var = y16Var.S0;
                if (u16Var != null) {
                    u16Var.invalidate();
                    return;
                }
                return;
            case 2:
                i18 i18Var = (i18) obj2;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i18Var.q1.a = yn2.f(floatValue3, ((Integer) obj).intValue(), i);
                e18 e18Var = i18Var.J0;
                if (e18Var != null) {
                    e18Var.invalidate();
                    return;
                }
                return;
            default:
                ((dma) obj2).e.S1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((gla) obj).invalidate();
                return;
        }
    }

    public m44(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.d = serializable;
        this.b = i;
    }
}
