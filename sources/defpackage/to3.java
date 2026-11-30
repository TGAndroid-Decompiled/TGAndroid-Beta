package defpackage;

import android.graphics.LinearGradient;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class to3 extends CharacterStyle implements UpdateAppearance {
    public final byte a;
    public final Object b;

    public to3(Object obj, byte b) {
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
                uo3 uo3Var = (uo3) obj;
                LinearGradient linearGradient = uo3Var.k;
                if (linearGradient != null && uo3Var.m > 0.0f) {
                    textPaint.setShader(linearGradient);
                    textPaint.setColor(-1);
                    return;
                }
                return;
            case 1:
                mrc mrcVar = (mrc) obj;
                float f = ((float) (orc.P3 - mrcVar.c)) / 360.0f;
                if (f <= 0.0f) {
                    A = mrcVar.d;
                } else if (f >= 1.0f) {
                    A = 1.0f;
                } else {
                    float f2 = mrcVar.d;
                    A = se4.A(1.0f, (float) Math.pow(1.0f - f, 3.0d), 1.0f - f2, f2);
                }
                float max = Math.max(0.0f, Math.min(1.0f, ((((float) (orc.P3 - mrcVar.c)) / 1500.0f) - 0.2f) / 0.8f));
                float B = irb.B(max, 2.0f, 3.0f, max * max);
                int alpha = textPaint.getAlpha();
                textPaint.setColor(fn2.f(B, orc.Q3, orc.R3));
                textPaint.setAlpha((int) (alpha * A));
                float f3 = orc.S3;
                if (f3 > 0.0f && B < 1.0f) {
                    textPaint.setShadowLayer(f3, 0.0f, 0.0f, xrb.p1((1.0f - B) * 0.55f * A, orc.Q3));
                    return;
                }
                return;
            default:
                yrc yrcVar = (yrc) obj;
                float f4 = ((float) (zrc.c2 - yrcVar.c)) / 360.0f;
                if (f4 <= 0.0f) {
                    A2 = yrcVar.d;
                } else if (f4 >= 1.0f) {
                    A2 = 1.0f;
                } else {
                    float f5 = yrcVar.d;
                    A2 = se4.A(1.0f, (float) Math.pow(1.0f - f4, 3.0d), 1.0f - f5, f5);
                }
                float b2 = zrc.b(((((float) (zrc.c2 - yrcVar.c)) / 1900.0f) - 0.2f) / 0.8f);
                float B2 = irb.B(b2, 2.0f, 3.0f, b2 * b2);
                int alpha2 = textPaint.getAlpha();
                textPaint.setColor(fn2.f(B2, zrc.Y1, zrc.Z1));
                textPaint.setAlpha((int) (alpha2 * A2));
                if (B2 < 1.0f) {
                    textPaint.setShadowLayer(zrc.a2, 0.0f, 0.0f, xrb.p1((1.0f - B2) * 0.55f * A2, zrc.Y1));
                    return;
                }
                return;
        }
    }
}
