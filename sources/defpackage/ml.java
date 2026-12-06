package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class ml extends CharacterStyle {
    public final byte a;
    public final Object b;

    public ml(t89 t89Var) {
        this.a = (byte) 1;
        this.b = t89Var;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                textPaint.setTypeface(ul.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(svb.w0(svb.n6, (nvb) obj));
                textPaint.setAlpha(alpha);
                return;
            case 1:
                textPaint.setColor(svb.v(svb.r1(0.55f, textPaint.getColor()), svb.r1(0.4f, ((t89) obj).J)));
                return;
            case 2:
                textPaint.setColor(svb.v(svb.r1(0.55f, textPaint.getColor()), svb.r1(0.4f, svb.w0(svb.Di, ((kt9) obj).a))));
                return;
            case 3:
                textPaint.setColor(((axc) obj).t0);
                return;
            default:
                float[] fArr = ((jzc) obj).b0;
                int i = -9577217;
                if (fArr != null) {
                    i = qo2.f(fArr[8], p0d.p(-9577217, 0, fArr), p0d.p(-9577217, 3, fArr));
                }
                textPaint.setColor(i);
                return;
        }
    }

    public ml(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
