package defpackage;

import android.graphics.LinearGradient;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class qq3 extends CharacterStyle implements UpdateAppearance {
    public final byte a;
    public final Object b;

    public qq3(Object obj, byte b) {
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
                rq3 rq3Var = (rq3) obj;
                LinearGradient linearGradient = rq3Var.k;
                if (linearGradient != null && rq3Var.m > 0.0f) {
                    textPaint.setShader(linearGradient);
                    textPaint.setColor(-1);
                    return;
                }
                return;
            case 1:
                bwc bwcVar = (bwc) obj;
                float f = ((float) (dwc.P3 - bwcVar.c)) / 360.0f;
                if (f <= 0.0f) {
                    A = bwcVar.d;
                } else if (f >= 1.0f) {
                    A = 1.0f;
                } else {
                    float f2 = bwcVar.d;
                    A = bh4.A(1.0f, (float) Math.pow(1.0f - f, 3.0d), 1.0f - f2, f2);
                }
                float max = Math.max(0.0f, Math.min(1.0f, ((((float) (dwc.P3 - bwcVar.c)) / 1500.0f) - 0.2f) / 0.8f));
                float B = kwb.B(max, 2.0f, 3.0f, max * max);
                int alpha = textPaint.getAlpha();
                textPaint.setColor(vo2.f(B, dwc.Q3, dwc.R3));
                textPaint.setAlpha((int) (alpha * A));
                float f3 = dwc.S3;
                if (f3 > 0.0f && B < 1.0f) {
                    textPaint.setShadowLayer(f3, 0.0f, 0.0f, nwb.r1((1.0f - B) * 0.55f * A, dwc.Q3));
                    return;
                }
                return;
            default:
                owc owcVar = (owc) obj;
                float f4 = ((float) (pwc.e2 - owcVar.c)) / 360.0f;
                if (f4 <= 0.0f) {
                    A2 = owcVar.d;
                } else if (f4 >= 1.0f) {
                    A2 = 1.0f;
                } else {
                    float f5 = owcVar.d;
                    A2 = bh4.A(1.0f, (float) Math.pow(1.0f - f4, 3.0d), 1.0f - f5, f5);
                }
                float b2 = pwc.b(((((float) (pwc.e2 - owcVar.c)) / 1900.0f) - 0.2f) / 0.8f);
                float B2 = kwb.B(b2, 2.0f, 3.0f, b2 * b2);
                int alpha2 = textPaint.getAlpha();
                textPaint.setColor(vo2.f(B2, pwc.a2, pwc.b2));
                textPaint.setAlpha((int) (alpha2 * A2));
                if (B2 < 1.0f) {
                    textPaint.setShadowLayer(pwc.c2, 0.0f, 0.0f, nwb.r1((1.0f - B2) * 0.55f * A2, pwc.a2));
                    return;
                }
                return;
        }
    }
}
