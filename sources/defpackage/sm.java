package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class sm extends CharacterStyle {
    public final byte a;
    public final Object b;

    public sm(gj9 gj9Var) {
        this.a = (byte) 1;
        this.b = gj9Var;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                textPaint.setTypeface(an.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(ord.u0(ord.h6, (krd) obj));
                textPaint.setAlpha(alpha);
                return;
            case 1:
                textPaint.setColor(ord.s(ord.q1(0.55f, textPaint.getColor()), ord.q1(0.4f, ((gj9) obj).M)));
                return;
            case 2:
                textPaint.setColor(ord.s(ord.q1(0.55f, textPaint.getColor()), ord.q1(0.4f, ord.u0(ord.xi, ((p3a) obj).a))));
                return;
            case 3:
                textPaint.setColor(((tve) obj).t0);
                return;
            default:
                float[] fArr = ((cye) obj).f0;
                int i = -9577217;
                if (fArr != null) {
                    i = gr2.f(fArr[8], jze.q(-9577217, 0, fArr), jze.q(-9577217, 3, fArr));
                }
                textPaint.setColor(i);
                return;
        }
    }

    public sm(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
