package defpackage;

import android.graphics.LinearGradient;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class fq3 extends CharacterStyle implements UpdateAppearance {
    public final byte a;
    public final Object b;

    public fq3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        float A;
        float A2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                gq3 gq3Var = (gq3) obj;
                LinearGradient linearGradient = gq3Var.k;
                if (linearGradient != null && gq3Var.m > 0.0f) {
                    textPaint.setShader(linearGradient);
                    textPaint.setColor(-1);
                    return;
                }
                return;
            case 1:
                jwf jwfVar = (jwf) obj;
                float f = ((float) (lwf.W3 - jwfVar.c)) / 360.0f;
                if (f <= 0.0f) {
                    A = jwfVar.d;
                } else if (f >= 1.0f) {
                    A = 1.0f;
                } else {
                    float f2 = jwfVar.d;
                    A = of4.A(1.0f, (float) Math.pow(1.0f - f, 3.0d), 1.0f - f2, f2);
                }
                float max = Math.max(0.0f, Math.min(1.0f, ((((float) (lwf.W3 - jwfVar.c)) / 1500.0f) - 0.2f) / 0.8f));
                float B = loa.B(max, 2.0f, 3.0f, max * max);
                int alpha = textPaint.getAlpha();
                textPaint.setColor(en2.f(B, lwf.X3, lwf.Y3));
                textPaint.setAlpha((int) (alpha * A));
                float f3 = lwf.Z3;
                if (f3 > 0.0f && B < 1.0f) {
                    textPaint.setShadowLayer(f3, 0.0f, 0.0f, ave.q1((1.0f - B) * 0.55f * A, lwf.X3));
                    return;
                }
                return;
            default:
                xwf xwfVar = (xwf) obj;
                float f4 = ((float) (ywf.h2 - xwfVar.c)) / 360.0f;
                if (f4 <= 0.0f) {
                    A2 = xwfVar.d;
                } else if (f4 >= 1.0f) {
                    A2 = 1.0f;
                } else {
                    float f5 = xwfVar.d;
                    A2 = of4.A(1.0f, (float) Math.pow(1.0f - f4, 3.0d), 1.0f - f5, f5);
                }
                float b2 = ywf.b(((((float) (ywf.h2 - xwfVar.c)) / 1900.0f) - 0.2f) / 0.8f);
                float B2 = loa.B(b2, 2.0f, 3.0f, b2 * b2);
                int alpha2 = textPaint.getAlpha();
                textPaint.setColor(en2.f(B2, ywf.d2, ywf.e2));
                textPaint.setAlpha((int) (alpha2 * A2));
                if (B2 < 1.0f) {
                    textPaint.setShadowLayer(ywf.f2, 0.0f, 0.0f, ave.q1((1.0f - B2) * 0.55f * A2, ywf.d2));
                    return;
                }
                return;
        }
    }
}
