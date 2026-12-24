package defpackage;

import android.graphics.LinearGradient;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class jr3 extends CharacterStyle implements UpdateAppearance {
    public final byte a;
    public final Object b;

    public jr3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        float z;
        float z2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                kr3 kr3Var = (kr3) obj;
                LinearGradient linearGradient = kr3Var.k;
                if (linearGradient != null && kr3Var.m > 0.0f) {
                    textPaint.setShader(linearGradient);
                    textPaint.setColor(-1);
                    return;
                }
                return;
            case 1:
                f1d f1dVar = (f1d) obj;
                float f = ((float) (h1d.T3 - f1dVar.c)) / 360.0f;
                if (f <= 0.0f) {
                    z = f1dVar.d;
                } else if (f >= 1.0f) {
                    z = 1.0f;
                } else {
                    float f2 = f1dVar.d;
                    z = ho4.z(1.0f, (float) Math.pow(1.0f - f, 3.0d), 1.0f - f2, f2);
                }
                float max = Math.max(0.0f, Math.min(1.0f, ((((float) (h1d.T3 - f1dVar.c)) / 1500.0f) - 0.2f) / 0.8f));
                float B = m0c.B(max, 2.0f, 3.0f, max * max);
                int alpha = textPaint.getAlpha();
                textPaint.setColor(fp2.f(B, h1d.U3, h1d.V3));
                textPaint.setAlpha((int) (alpha * z));
                float f3 = h1d.W3;
                if (f3 > 0.0f && B < 1.0f) {
                    textPaint.setShadowLayer(f3, 0.0f, 0.0f, p0c.p1((1.0f - B) * 0.55f * z, h1d.U3));
                    return;
                }
                return;
            default:
                s1d s1dVar = (s1d) obj;
                float f4 = ((float) (t1d.e2 - s1dVar.c)) / 360.0f;
                if (f4 <= 0.0f) {
                    z2 = s1dVar.d;
                } else if (f4 >= 1.0f) {
                    z2 = 1.0f;
                } else {
                    float f5 = s1dVar.d;
                    z2 = ho4.z(1.0f, (float) Math.pow(1.0f - f4, 3.0d), 1.0f - f5, f5);
                }
                float b2 = t1d.b(((((float) (t1d.e2 - s1dVar.c)) / 1900.0f) - 0.2f) / 0.8f);
                float B2 = m0c.B(b2, 2.0f, 3.0f, b2 * b2);
                int alpha2 = textPaint.getAlpha();
                textPaint.setColor(fp2.f(B2, t1d.a2, t1d.b2));
                textPaint.setAlpha((int) (alpha2 * z2));
                if (B2 < 1.0f) {
                    textPaint.setShadowLayer(t1d.c2, 0.0f, 0.0f, p0c.p1((1.0f - B2) * 0.55f * z2, t1d.a2));
                    return;
                }
                return;
        }
    }
}
