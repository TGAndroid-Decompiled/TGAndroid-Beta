package defpackage;

import android.graphics.LinearGradient;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class iq3 extends CharacterStyle implements UpdateAppearance {
    public final byte a;
    public final Object b;

    public iq3(Object obj, byte b) {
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
                jq3 jq3Var = (jq3) obj;
                LinearGradient linearGradient = jq3Var.k;
                if (linearGradient != null && jq3Var.m > 0.0f) {
                    textPaint.setShader(linearGradient);
                    textPaint.setColor(-1);
                    return;
                }
                return;
            case 1:
                bvc bvcVar = (bvc) obj;
                float f = ((float) (dvc.P3 - bvcVar.c)) / 360.0f;
                if (f <= 0.0f) {
                    A = bvcVar.d;
                } else if (f >= 1.0f) {
                    A = 1.0f;
                } else {
                    float f2 = bvcVar.d;
                    A = tg4.A(1.0f, (float) Math.pow(1.0f - f, 3.0d), 1.0f - f2, f2);
                }
                float max = Math.max(0.0f, Math.min(1.0f, ((((float) (dvc.P3 - bvcVar.c)) / 1500.0f) - 0.2f) / 0.8f));
                float B = wub.B(max, 2.0f, 3.0f, max * max);
                int alpha = textPaint.getAlpha();
                textPaint.setColor(mo2.f(B, dvc.Q3, dvc.R3));
                textPaint.setAlpha((int) (alpha * A));
                float f3 = dvc.S3;
                if (f3 > 0.0f && B < 1.0f) {
                    textPaint.setShadowLayer(f3, 0.0f, 0.0f, lvb.p1((1.0f - B) * 0.55f * A, dvc.Q3));
                    return;
                }
                return;
            default:
                nvc nvcVar = (nvc) obj;
                float f4 = ((float) (ovc.e2 - nvcVar.c)) / 360.0f;
                if (f4 <= 0.0f) {
                    A2 = nvcVar.d;
                } else if (f4 >= 1.0f) {
                    A2 = 1.0f;
                } else {
                    float f5 = nvcVar.d;
                    A2 = tg4.A(1.0f, (float) Math.pow(1.0f - f4, 3.0d), 1.0f - f5, f5);
                }
                float b2 = ovc.b(((((float) (ovc.e2 - nvcVar.c)) / 1900.0f) - 0.2f) / 0.8f);
                float B2 = wub.B(b2, 2.0f, 3.0f, b2 * b2);
                int alpha2 = textPaint.getAlpha();
                textPaint.setColor(mo2.f(B2, ovc.a2, ovc.b2));
                textPaint.setAlpha((int) (alpha2 * A2));
                if (B2 < 1.0f) {
                    textPaint.setShadowLayer(ovc.c2, 0.0f, 0.0f, lvb.p1((1.0f - B2) * 0.55f * A2, ovc.a2));
                    return;
                }
                return;
        }
    }
}
