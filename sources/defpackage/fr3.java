package defpackage;

import android.graphics.LinearGradient;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class fr3 extends CharacterStyle implements UpdateAppearance {
    public final byte a;
    public final Object b;

    public fr3(Object obj, byte b) {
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
                gr3 gr3Var = (gr3) obj;
                LinearGradient linearGradient = gr3Var.k;
                if (linearGradient != null && gr3Var.m > 0.0f) {
                    textPaint.setShader(linearGradient);
                    textPaint.setColor(-1);
                    return;
                }
                return;
            case 1:
                txc txcVar = (txc) obj;
                float f = ((float) (vxc.T3 - txcVar.c)) / 360.0f;
                if (f <= 0.0f) {
                    z = txcVar.d;
                } else if (f >= 1.0f) {
                    z = 1.0f;
                } else {
                    float f2 = txcVar.d;
                    z = io4.z(1.0f, (float) Math.pow(1.0f - f, 3.0d), 1.0f - f2, f2);
                }
                float max = Math.max(0.0f, Math.min(1.0f, ((((float) (vxc.T3 - txcVar.c)) / 1500.0f) - 0.2f) / 0.8f));
                float z3 = j4c.z(max, 2.0f, 3.0f, max * max);
                int alpha = textPaint.getAlpha();
                textPaint.setColor(hp2.f(z3, vxc.U3, vxc.V3));
                textPaint.setAlpha((int) (alpha * z));
                float f3 = vxc.W3;
                if (f3 > 0.0f && z3 < 1.0f) {
                    textPaint.setShadowLayer(f3, 0.0f, 0.0f, cyb.p1((1.0f - z3) * 0.55f * z, vxc.U3));
                    return;
                }
                return;
            default:
                hyc hycVar = (hyc) obj;
                float f4 = ((float) (iyc.e2 - hycVar.c)) / 360.0f;
                if (f4 <= 0.0f) {
                    z2 = hycVar.d;
                } else if (f4 >= 1.0f) {
                    z2 = 1.0f;
                } else {
                    float f5 = hycVar.d;
                    z2 = io4.z(1.0f, (float) Math.pow(1.0f - f4, 3.0d), 1.0f - f5, f5);
                }
                float b2 = iyc.b(((((float) (iyc.e2 - hycVar.c)) / 1900.0f) - 0.2f) / 0.8f);
                float z4 = j4c.z(b2, 2.0f, 3.0f, b2 * b2);
                int alpha2 = textPaint.getAlpha();
                textPaint.setColor(hp2.f(z4, iyc.a2, iyc.b2));
                textPaint.setAlpha((int) (alpha2 * z2));
                if (z4 < 1.0f) {
                    textPaint.setShadowLayer(iyc.c2, 0.0f, 0.0f, cyb.p1((1.0f - z4) * 0.55f * z2, iyc.a2));
                    return;
                }
                return;
        }
    }
}
