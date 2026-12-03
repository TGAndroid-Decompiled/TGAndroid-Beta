package defpackage;

import android.graphics.LinearGradient;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class hq3 extends CharacterStyle implements UpdateAppearance {
    public final byte a;
    public final Object b;

    public hq3(Object obj, byte b) {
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
                iq3 iq3Var = (iq3) obj;
                LinearGradient linearGradient = iq3Var.k;
                if (linearGradient != null && iq3Var.m > 0.0f) {
                    textPaint.setShader(linearGradient);
                    textPaint.setColor(-1);
                    return;
                }
                return;
            case 1:
                ltc ltcVar = (ltc) obj;
                float f = ((float) (ntc.P3 - ltcVar.c)) / 360.0f;
                if (f <= 0.0f) {
                    A = ltcVar.d;
                } else if (f >= 1.0f) {
                    A = 1.0f;
                } else {
                    float f2 = ltcVar.d;
                    A = ig4.A(1.0f, (float) Math.pow(1.0f - f, 3.0d), 1.0f - f2, f2);
                }
                float max = Math.max(0.0f, Math.min(1.0f, ((((float) (ntc.P3 - ltcVar.c)) / 1500.0f) - 0.2f) / 0.8f));
                float B = ttb.B(max, 2.0f, 3.0f, max * max);
                int alpha = textPaint.getAlpha();
                textPaint.setColor(lo2.f(B, ntc.Q3, ntc.R3));
                textPaint.setAlpha((int) (alpha * A));
                float f3 = ntc.S3;
                if (f3 > 0.0f && B < 1.0f) {
                    textPaint.setShadowLayer(f3, 0.0f, 0.0f, wtb.p1((1.0f - B) * 0.55f * A, ntc.Q3));
                    return;
                }
                return;
            default:
                xtc xtcVar = (xtc) obj;
                float f4 = ((float) (ytc.e2 - xtcVar.c)) / 360.0f;
                if (f4 <= 0.0f) {
                    A2 = xtcVar.d;
                } else if (f4 >= 1.0f) {
                    A2 = 1.0f;
                } else {
                    float f5 = xtcVar.d;
                    A2 = ig4.A(1.0f, (float) Math.pow(1.0f - f4, 3.0d), 1.0f - f5, f5);
                }
                float b2 = ytc.b(((((float) (ytc.e2 - xtcVar.c)) / 1900.0f) - 0.2f) / 0.8f);
                float B2 = ttb.B(b2, 2.0f, 3.0f, b2 * b2);
                int alpha2 = textPaint.getAlpha();
                textPaint.setColor(lo2.f(B2, ytc.a2, ytc.b2));
                textPaint.setAlpha((int) (alpha2 * A2));
                if (B2 < 1.0f) {
                    textPaint.setShadowLayer(ytc.c2, 0.0f, 0.0f, wtb.p1((1.0f - B2) * 0.55f * A2, ytc.a2));
                    return;
                }
                return;
        }
    }
}
