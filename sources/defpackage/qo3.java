package defpackage;

import android.graphics.LinearGradient;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class qo3 extends CharacterStyle implements UpdateAppearance {
    public final byte a;
    public final Object b;

    public qo3(Object obj, byte b) {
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
                ro3 ro3Var = (ro3) obj;
                LinearGradient linearGradient = ro3Var.k;
                if (linearGradient != null && ro3Var.m > 0.0f) {
                    textPaint.setShader(linearGradient);
                    textPaint.setColor(-1);
                    return;
                }
                return;
            case 1:
                cqc cqcVar = (cqc) obj;
                float f = ((float) (eqc.P3 - cqcVar.c)) / 360.0f;
                if (f <= 0.0f) {
                    A = cqcVar.d;
                } else if (f >= 1.0f) {
                    A = 1.0f;
                } else {
                    float f2 = cqcVar.d;
                    A = me4.A(1.0f, (float) Math.pow(1.0f - f, 3.0d), 1.0f - f2, f2);
                }
                float max = Math.max(0.0f, Math.min(1.0f, ((((float) (eqc.P3 - cqcVar.c)) / 1500.0f) - 0.2f) / 0.8f));
                float B = mqb.B(max, 2.0f, 3.0f, max * max);
                int alpha = textPaint.getAlpha();
                textPaint.setColor(en2.f(B, eqc.Q3, eqc.R3));
                textPaint.setAlpha((int) (alpha * A));
                float f3 = eqc.S3;
                if (f3 > 0.0f && B < 1.0f) {
                    textPaint.setShadowLayer(f3, 0.0f, 0.0f, pqb.p1((1.0f - B) * 0.55f * A, eqc.Q3));
                    return;
                }
                return;
            default:
                oqc oqcVar = (oqc) obj;
                float f4 = ((float) (pqc.c2 - oqcVar.c)) / 360.0f;
                if (f4 <= 0.0f) {
                    A2 = oqcVar.d;
                } else if (f4 >= 1.0f) {
                    A2 = 1.0f;
                } else {
                    float f5 = oqcVar.d;
                    A2 = me4.A(1.0f, (float) Math.pow(1.0f - f4, 3.0d), 1.0f - f5, f5);
                }
                float b2 = pqc.b(((((float) (pqc.c2 - oqcVar.c)) / 1900.0f) - 0.2f) / 0.8f);
                float B2 = mqb.B(b2, 2.0f, 3.0f, b2 * b2);
                int alpha2 = textPaint.getAlpha();
                textPaint.setColor(en2.f(B2, pqc.Y1, pqc.Z1));
                textPaint.setAlpha((int) (alpha2 * A2));
                if (B2 < 1.0f) {
                    textPaint.setShadowLayer(pqc.a2, 0.0f, 0.0f, pqb.p1((1.0f - B2) * 0.55f * A2, pqc.Y1));
                    return;
                }
                return;
        }
    }
}
