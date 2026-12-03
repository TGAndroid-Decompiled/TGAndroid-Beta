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
        float z;
        float z2;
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
                mtc mtcVar = (mtc) obj;
                float f = ((float) (otc.P3 - mtcVar.c)) / 360.0f;
                if (f <= 0.0f) {
                    z = mtcVar.d;
                } else if (f >= 1.0f) {
                    z = 1.0f;
                } else {
                    float f2 = mtcVar.d;
                    z = en4.z(1.0f, (float) Math.pow(1.0f - f, 3.0d), 1.0f - f2, f2);
                }
                float max = Math.max(0.0f, Math.min(1.0f, ((((float) (otc.P3 - mtcVar.c)) / 1500.0f) - 0.2f) / 0.8f));
                float z3 = zzb.z(max, 2.0f, 3.0f, max * max);
                int alpha = textPaint.getAlpha();
                textPaint.setColor(mo2.f(z3, otc.Q3, otc.R3));
                textPaint.setAlpha((int) (alpha * z));
                float f3 = otc.S3;
                if (f3 > 0.0f && z3 < 1.0f) {
                    textPaint.setShadowLayer(f3, 0.0f, 0.0f, wtb.p1((1.0f - z3) * 0.55f * z, otc.Q3));
                    return;
                }
                return;
            default:
                ytc ytcVar = (ytc) obj;
                float f4 = ((float) (ztc.e2 - ytcVar.c)) / 360.0f;
                if (f4 <= 0.0f) {
                    z2 = ytcVar.d;
                } else if (f4 >= 1.0f) {
                    z2 = 1.0f;
                } else {
                    float f5 = ytcVar.d;
                    z2 = en4.z(1.0f, (float) Math.pow(1.0f - f4, 3.0d), 1.0f - f5, f5);
                }
                float b2 = ztc.b(((((float) (ztc.e2 - ytcVar.c)) / 1900.0f) - 0.2f) / 0.8f);
                float z4 = zzb.z(b2, 2.0f, 3.0f, b2 * b2);
                int alpha2 = textPaint.getAlpha();
                textPaint.setColor(mo2.f(z4, ztc.a2, ztc.b2));
                textPaint.setAlpha((int) (alpha2 * z2));
                if (z4 < 1.0f) {
                    textPaint.setShadowLayer(ztc.c2, 0.0f, 0.0f, wtb.p1((1.0f - z4) * 0.55f * z2, ztc.a2));
                    return;
                }
                return;
        }
    }
}
