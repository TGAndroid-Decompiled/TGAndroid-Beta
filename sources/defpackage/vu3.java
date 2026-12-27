package defpackage;

import android.graphics.LinearGradient;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class vu3 extends CharacterStyle implements UpdateAppearance {
    public final byte a;
    public final Object b;

    public vu3(Object obj, byte b) {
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
                wu3 wu3Var = (wu3) obj;
                LinearGradient linearGradient = wu3Var.k;
                if (linearGradient != null && wu3Var.m > 0.0f) {
                    textPaint.setShader(linearGradient);
                    textPaint.setColor(-1);
                    return;
                }
                return;
            case 1:
                zte zteVar = (zte) obj;
                float f = ((float) (bue.W3 - zteVar.c)) / 360.0f;
                if (f <= 0.0f) {
                    z = zteVar.d;
                } else if (f >= 1.0f) {
                    z = 1.0f;
                } else {
                    float f2 = zteVar.d;
                    z = kl4.z(1.0f, (float) Math.pow(1.0f - f, 3.0d), 1.0f - f2, f2);
                }
                float max = Math.max(0.0f, Math.min(1.0f, ((((float) (bue.W3 - zteVar.c)) / 1500.0f) - 0.2f) / 0.8f));
                float B = ayb.B(max, 2.0f, 3.0f, max * max);
                int alpha = textPaint.getAlpha();
                textPaint.setColor(gr2.f(B, bue.X3, bue.Y3));
                textPaint.setAlpha((int) (alpha * z));
                float f3 = bue.Z3;
                if (f3 > 0.0f && B < 1.0f) {
                    textPaint.setShadowLayer(f3, 0.0f, 0.0f, ord.q1((1.0f - B) * 0.55f * z, bue.X3));
                    return;
                }
                return;
            default:
                nue nueVar = (nue) obj;
                float f4 = ((float) (oue.h2 - nueVar.c)) / 360.0f;
                if (f4 <= 0.0f) {
                    z2 = nueVar.d;
                } else if (f4 >= 1.0f) {
                    z2 = 1.0f;
                } else {
                    float f5 = nueVar.d;
                    z2 = kl4.z(1.0f, (float) Math.pow(1.0f - f4, 3.0d), 1.0f - f5, f5);
                }
                float b2 = oue.b(((((float) (oue.h2 - nueVar.c)) / 1900.0f) - 0.2f) / 0.8f);
                float B2 = ayb.B(b2, 2.0f, 3.0f, b2 * b2);
                int alpha2 = textPaint.getAlpha();
                textPaint.setColor(gr2.f(B2, oue.d2, oue.e2));
                textPaint.setAlpha((int) (alpha2 * z2));
                if (B2 < 1.0f) {
                    textPaint.setShadowLayer(oue.f2, 0.0f, 0.0f, ord.q1((1.0f - B2) * 0.55f * z2, oue.d2));
                    return;
                }
                return;
        }
    }
}
