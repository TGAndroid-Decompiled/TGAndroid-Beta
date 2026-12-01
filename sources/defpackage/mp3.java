package defpackage;

import android.graphics.LinearGradient;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class mp3 extends CharacterStyle implements UpdateAppearance {
    public final byte a;
    public final Object b;

    public mp3(Object obj, byte b) {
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
                np3 np3Var = (np3) obj;
                LinearGradient linearGradient = np3Var.k;
                if (linearGradient != null && np3Var.m > 0.0f) {
                    textPaint.setShader(linearGradient);
                    textPaint.setColor(-1);
                    return;
                }
                return;
            case 1:
                msc mscVar = (msc) obj;
                float f = ((float) (osc.P3 - mscVar.c)) / 360.0f;
                if (f <= 0.0f) {
                    A = mscVar.d;
                } else if (f >= 1.0f) {
                    A = 1.0f;
                } else {
                    float f2 = mscVar.d;
                    A = nf4.A(1.0f, (float) Math.pow(1.0f - f, 3.0d), 1.0f - f2, f2);
                }
                float max = Math.max(0.0f, Math.min(1.0f, ((((float) (osc.P3 - mscVar.c)) / 1500.0f) - 0.2f) / 0.8f));
                float B = ksb.B(max, 2.0f, 3.0f, max * max);
                int alpha = textPaint.getAlpha();
                textPaint.setColor(yn2.f(B, osc.Q3, osc.R3));
                textPaint.setAlpha((int) (alpha * A));
                float f3 = osc.S3;
                if (f3 > 0.0f && B < 1.0f) {
                    textPaint.setShadowLayer(f3, 0.0f, 0.0f, zsb.p1((1.0f - B) * 0.55f * A, osc.Q3));
                    return;
                }
                return;
            default:
                ysc yscVar = (ysc) obj;
                float f4 = ((float) (zsc.c2 - yscVar.c)) / 360.0f;
                if (f4 <= 0.0f) {
                    A2 = yscVar.d;
                } else if (f4 >= 1.0f) {
                    A2 = 1.0f;
                } else {
                    float f5 = yscVar.d;
                    A2 = nf4.A(1.0f, (float) Math.pow(1.0f - f4, 3.0d), 1.0f - f5, f5);
                }
                float b2 = zsc.b(((((float) (zsc.c2 - yscVar.c)) / 1900.0f) - 0.2f) / 0.8f);
                float B2 = ksb.B(b2, 2.0f, 3.0f, b2 * b2);
                int alpha2 = textPaint.getAlpha();
                textPaint.setColor(yn2.f(B2, zsc.Y1, zsc.Z1));
                textPaint.setAlpha((int) (alpha2 * A2));
                if (B2 < 1.0f) {
                    textPaint.setShadowLayer(zsc.a2, 0.0f, 0.0f, zsb.p1((1.0f - B2) * 0.55f * A2, zsc.Y1));
                    return;
                }
                return;
        }
    }
}
