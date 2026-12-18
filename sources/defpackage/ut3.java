package defpackage;

import android.graphics.LinearGradient;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class ut3 extends CharacterStyle implements UpdateAppearance {
    public final byte a;
    public final Object b;

    public ut3(Object obj, byte b) {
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
                vt3 vt3Var = (vt3) obj;
                LinearGradient linearGradient = vt3Var.k;
                if (linearGradient != null && vt3Var.m > 0.0f) {
                    textPaint.setShader(linearGradient);
                    textPaint.setColor(-1);
                    return;
                }
                return;
            case 1:
                h8d h8dVar = (h8d) obj;
                float f = ((float) (j8d.W3 - h8dVar.c)) / 360.0f;
                if (f <= 0.0f) {
                    z = h8dVar.d;
                } else if (f >= 1.0f) {
                    z = 1.0f;
                } else {
                    float f2 = h8dVar.d;
                    z = nk4.z(1.0f, (float) Math.pow(1.0f - f, 3.0d), 1.0f - f2, f2);
                }
                float max = Math.max(0.0f, Math.min(1.0f, ((((float) (j8d.W3 - h8dVar.c)) / 1500.0f) - 0.2f) / 0.8f));
                float B = cyb.B(max, 2.0f, 3.0f, max * max);
                int alpha = textPaint.getAlpha();
                textPaint.setColor(lq2.f(B, j8d.X3, j8d.Y3));
                textPaint.setAlpha((int) (alpha * z));
                float f3 = j8d.Z3;
                if (f3 > 0.0f && B < 1.0f) {
                    textPaint.setShadowLayer(f3, 0.0f, 0.0f, j6c.p1((1.0f - B) * 0.55f * z, j8d.X3));
                    return;
                }
                return;
            default:
                u8d u8dVar = (u8d) obj;
                float f4 = ((float) (v8d.h2 - u8dVar.c)) / 360.0f;
                if (f4 <= 0.0f) {
                    z2 = u8dVar.d;
                } else if (f4 >= 1.0f) {
                    z2 = 1.0f;
                } else {
                    float f5 = u8dVar.d;
                    z2 = nk4.z(1.0f, (float) Math.pow(1.0f - f4, 3.0d), 1.0f - f5, f5);
                }
                float b2 = v8d.b(((((float) (v8d.h2 - u8dVar.c)) / 1900.0f) - 0.2f) / 0.8f);
                float B2 = cyb.B(b2, 2.0f, 3.0f, b2 * b2);
                int alpha2 = textPaint.getAlpha();
                textPaint.setColor(lq2.f(B2, v8d.d2, v8d.e2));
                textPaint.setAlpha((int) (alpha2 * z2));
                if (B2 < 1.0f) {
                    textPaint.setShadowLayer(v8d.f2, 0.0f, 0.0f, j6c.p1((1.0f - B2) * 0.55f * z2, v8d.d2));
                    return;
                }
                return;
        }
    }
}
