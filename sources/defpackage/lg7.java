package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class lg7 extends CharacterStyle {
    public final byte a;

    public lg7(mg7 mg7Var) {
        this.a = (byte) 0;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setTypeface(cn.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(d7c.v0(null, d7c.h6, false));
                textPaint.setAlpha(alpha);
                return;
            case 1:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(d7c.N2.getColor());
                return;
            case 2:
                textPaint.setColor(d7c.i2.linkColor);
                return;
            case 3:
                return;
            default:
                textPaint.setAlpha(128);
                return;
        }
    }

    public lg7(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
