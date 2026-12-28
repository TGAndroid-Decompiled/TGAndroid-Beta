package defpackage;

import android.graphics.LinearGradient;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class ur3 extends CharacterStyle implements UpdateAppearance {
    public final byte a;
    public final Object b;

    public ur3(Object obj, byte b) {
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
                vr3 vr3Var = (vr3) obj;
                LinearGradient linearGradient = vr3Var.k;
                if (linearGradient != null && vr3Var.m > 0.0f) {
                    textPaint.setShader(linearGradient);
                    textPaint.setColor(-1);
                    return;
                }
                return;
            case 1:
                lkf lkfVar = (lkf) obj;
                float f = ((float) (nkf.W3 - lkfVar.c)) / 360.0f;
                if (f <= 0.0f) {
                    z = lkfVar.d;
                } else if (f >= 1.0f) {
                    z = 1.0f;
                } else {
                    float f2 = lkfVar.d;
                    z = rh4.z(1.0f, (float) Math.pow(1.0f - f, 3.0d), 1.0f - f2, f2);
                }
                float max = Math.max(0.0f, Math.min(1.0f, ((((float) (nkf.W3 - lkfVar.c)) / 1500.0f) - 0.2f) / 0.8f));
                float B = emb.B(max, 2.0f, 3.0f, max * max);
                int alpha = textPaint.getAlpha();
                textPaint.setColor(ro2.f(B, nkf.X3, nkf.Y3));
                textPaint.setAlpha((int) (alpha * z));
                float f3 = nkf.Z3;
                if (f3 > 0.0f && B < 1.0f) {
                    textPaint.setShadowLayer(f3, 0.0f, 0.0f, aje.q1((1.0f - B) * 0.55f * z, nkf.X3));
                    return;
                }
                return;
            default:
                alf alfVar = (alf) obj;
                float f4 = ((float) (blf.h2 - alfVar.c)) / 360.0f;
                if (f4 <= 0.0f) {
                    z2 = alfVar.d;
                } else if (f4 >= 1.0f) {
                    z2 = 1.0f;
                } else {
                    float f5 = alfVar.d;
                    z2 = rh4.z(1.0f, (float) Math.pow(1.0f - f4, 3.0d), 1.0f - f5, f5);
                }
                float b2 = blf.b(((((float) (blf.h2 - alfVar.c)) / 1900.0f) - 0.2f) / 0.8f);
                float B2 = emb.B(b2, 2.0f, 3.0f, b2 * b2);
                int alpha2 = textPaint.getAlpha();
                textPaint.setColor(ro2.f(B2, blf.d2, blf.e2));
                textPaint.setAlpha((int) (alpha2 * z2));
                if (B2 < 1.0f) {
                    textPaint.setShadowLayer(blf.f2, 0.0f, 0.0f, aje.q1((1.0f - B2) * 0.55f * z2, blf.d2));
                    return;
                }
                return;
        }
    }
}
