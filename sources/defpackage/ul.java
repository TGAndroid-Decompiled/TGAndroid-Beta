package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class ul extends CharacterStyle {
    public final byte a;
    public final Object b;

    public ul(rh9 rh9Var) {
        this.a = (byte) 1;
        this.b = rh9Var;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                textPaint.setTypeface(cm.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(j6c.u0(j6c.h6, (f6c) obj));
                textPaint.setAlpha(alpha);
                return;
            case 1:
                textPaint.setColor(j6c.s(j6c.p1(0.55f, textPaint.getColor()), j6c.p1(0.4f, ((rh9) obj).M)));
                return;
            case 2:
                textPaint.setColor(j6c.s(j6c.p1(0.55f, textPaint.getColor()), j6c.p1(0.4f, j6c.u0(j6c.xi, ((g2a) obj).a))));
                return;
            case 3:
                textPaint.setColor(((aad) obj).t0);
                return;
            default:
                float[] fArr = ((hcd) obj).f0;
                int i = -9577217;
                if (fArr != null) {
                    i = lq2.f(fArr[8], ndd.p(-9577217, 0, fArr), ndd.p(-9577217, 3, fArr));
                }
                textPaint.setColor(i);
                return;
        }
    }

    public ul(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
