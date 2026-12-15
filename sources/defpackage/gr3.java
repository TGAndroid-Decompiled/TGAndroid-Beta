package defpackage;

import android.graphics.LinearGradient;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class gr3 extends CharacterStyle implements UpdateAppearance {
    public final byte a;
    public final Object b;

    public gr3(Object obj, byte b) {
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
                hr3 hr3Var = (hr3) obj;
                LinearGradient linearGradient = hr3Var.k;
                if (linearGradient != null && hr3Var.m > 0.0f) {
                    textPaint.setShader(linearGradient);
                    textPaint.setColor(-1);
                    return;
                }
                return;
            case 1:
                wxc wxcVar = (wxc) obj;
                float f = ((float) (yxc.T3 - wxcVar.c)) / 360.0f;
                if (f <= 0.0f) {
                    z = wxcVar.d;
                } else if (f >= 1.0f) {
                    z = 1.0f;
                } else {
                    float f2 = wxcVar.d;
                    z = jo4.z(1.0f, (float) Math.pow(1.0f - f, 3.0d), 1.0f - f2, f2);
                }
                float max = Math.max(0.0f, Math.min(1.0f, ((((float) (yxc.T3 - wxcVar.c)) / 1500.0f) - 0.2f) / 0.8f));
                float z3 = l4c.z(max, 2.0f, 3.0f, max * max);
                int alpha = textPaint.getAlpha();
                textPaint.setColor(hp2.f(z3, yxc.U3, yxc.V3));
                textPaint.setAlpha((int) (alpha * z));
                float f3 = yxc.W3;
                if (f3 > 0.0f && z3 < 1.0f) {
                    textPaint.setShadowLayer(f3, 0.0f, 0.0f, eyb.p1((1.0f - z3) * 0.55f * z, yxc.U3));
                    return;
                }
                return;
            default:
                jyc jycVar = (jyc) obj;
                float f4 = ((float) (kyc.e2 - jycVar.c)) / 360.0f;
                if (f4 <= 0.0f) {
                    z2 = jycVar.d;
                } else if (f4 >= 1.0f) {
                    z2 = 1.0f;
                } else {
                    float f5 = jycVar.d;
                    z2 = jo4.z(1.0f, (float) Math.pow(1.0f - f4, 3.0d), 1.0f - f5, f5);
                }
                float b2 = kyc.b(((((float) (kyc.e2 - jycVar.c)) / 1900.0f) - 0.2f) / 0.8f);
                float z4 = l4c.z(b2, 2.0f, 3.0f, b2 * b2);
                int alpha2 = textPaint.getAlpha();
                textPaint.setColor(hp2.f(z4, kyc.a2, kyc.b2));
                textPaint.setAlpha((int) (alpha2 * z2));
                if (z4 < 1.0f) {
                    textPaint.setShadowLayer(kyc.c2, 0.0f, 0.0f, eyb.p1((1.0f - z4) * 0.55f * z2, kyc.a2));
                    return;
                }
                return;
        }
    }
}
