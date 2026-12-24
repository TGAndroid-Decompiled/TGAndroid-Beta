package defpackage;

import android.graphics.LinearGradient;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class bv3 extends CharacterStyle implements UpdateAppearance {
    public final byte a;
    public final Object b;

    public bv3(Object obj, byte b) {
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
                cv3 cv3Var = (cv3) obj;
                LinearGradient linearGradient = cv3Var.k;
                if (linearGradient != null && cv3Var.m > 0.0f) {
                    textPaint.setShader(linearGradient);
                    textPaint.setColor(-1);
                    return;
                }
                return;
            case 1:
                tad tadVar = (tad) obj;
                float f = ((float) (vad.W3 - tadVar.c)) / 360.0f;
                if (f <= 0.0f) {
                    z = tadVar.d;
                } else if (f >= 1.0f) {
                    z = 1.0f;
                } else {
                    float f2 = tadVar.d;
                    z = rl4.z(1.0f, (float) Math.pow(1.0f - f, 3.0d), 1.0f - f2, f2);
                }
                float max = Math.max(0.0f, Math.min(1.0f, ((((float) (vad.W3 - tadVar.c)) / 1500.0f) - 0.2f) / 0.8f));
                float B = xyb.B(max, 2.0f, 3.0f, max * max);
                int alpha = textPaint.getAlpha();
                textPaint.setColor(or2.f(B, vad.X3, vad.Y3));
                textPaint.setAlpha((int) (alpha * z));
                float f3 = vad.Z3;
                if (f3 > 0.0f && B < 1.0f) {
                    textPaint.setShadowLayer(f3, 0.0f, 0.0f, l8c.q1((1.0f - B) * 0.55f * z, vad.X3));
                    return;
                }
                return;
            default:
                gbd gbdVar = (gbd) obj;
                float f4 = ((float) (hbd.h2 - gbdVar.c)) / 360.0f;
                if (f4 <= 0.0f) {
                    z2 = gbdVar.d;
                } else if (f4 >= 1.0f) {
                    z2 = 1.0f;
                } else {
                    float f5 = gbdVar.d;
                    z2 = rl4.z(1.0f, (float) Math.pow(1.0f - f4, 3.0d), 1.0f - f5, f5);
                }
                float b2 = hbd.b(((((float) (hbd.h2 - gbdVar.c)) / 1900.0f) - 0.2f) / 0.8f);
                float B2 = xyb.B(b2, 2.0f, 3.0f, b2 * b2);
                int alpha2 = textPaint.getAlpha();
                textPaint.setColor(or2.f(B2, hbd.d2, hbd.e2));
                textPaint.setAlpha((int) (alpha2 * z2));
                if (B2 < 1.0f) {
                    textPaint.setShadowLayer(hbd.f2, 0.0f, 0.0f, l8c.q1((1.0f - B2) * 0.55f * z2, hbd.d2));
                    return;
                }
                return;
        }
    }
}
