package defpackage;

import android.graphics.LinearGradient;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class np3 extends CharacterStyle implements UpdateAppearance {
    public final byte a;
    public final Object b;

    public np3(Object obj, byte b) {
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
                op3 op3Var = (op3) obj;
                LinearGradient linearGradient = op3Var.k;
                if (linearGradient != null && op3Var.m > 0.0f) {
                    textPaint.setShader(linearGradient);
                    textPaint.setColor(-1);
                    return;
                }
                return;
            case 1:
                mqc mqcVar = (mqc) obj;
                float f = ((float) (oqc.P3 - mqcVar.c)) / 360.0f;
                if (f <= 0.0f) {
                    A = mqcVar.d;
                } else if (f >= 1.0f) {
                    A = 1.0f;
                } else {
                    float f2 = mqcVar.d;
                    A = te4.A(1.0f, (float) Math.pow(1.0f - f, 3.0d), 1.0f - f2, f2);
                }
                float max = Math.max(0.0f, Math.min(1.0f, ((((float) (oqc.P3 - mqcVar.c)) / 1500.0f) - 0.2f) / 0.8f));
                float B = yqb.B(max, 2.0f, 3.0f, max * max);
                int alpha = textPaint.getAlpha();
                textPaint.setColor(co2.f(B, oqc.Q3, oqc.R3));
                textPaint.setAlpha((int) (alpha * A));
                float f3 = oqc.S3;
                if (f3 > 0.0f && B < 1.0f) {
                    textPaint.setShadowLayer(f3, 0.0f, 0.0f, brb.p1((1.0f - B) * 0.55f * A, oqc.Q3));
                    return;
                }
                return;
            default:
                yqc yqcVar = (yqc) obj;
                float f4 = ((float) (zqc.c2 - yqcVar.c)) / 360.0f;
                if (f4 <= 0.0f) {
                    A2 = yqcVar.d;
                } else if (f4 >= 1.0f) {
                    A2 = 1.0f;
                } else {
                    float f5 = yqcVar.d;
                    A2 = te4.A(1.0f, (float) Math.pow(1.0f - f4, 3.0d), 1.0f - f5, f5);
                }
                float b2 = zqc.b(((((float) (zqc.c2 - yqcVar.c)) / 1900.0f) - 0.2f) / 0.8f);
                float B2 = yqb.B(b2, 2.0f, 3.0f, b2 * b2);
                int alpha2 = textPaint.getAlpha();
                textPaint.setColor(co2.f(B2, zqc.Y1, zqc.Z1));
                textPaint.setAlpha((int) (alpha2 * A2));
                if (B2 < 1.0f) {
                    textPaint.setShadowLayer(zqc.a2, 0.0f, 0.0f, brb.p1((1.0f - B2) * 0.55f * A2, zqc.Y1));
                    return;
                }
                return;
        }
    }
}
