package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class ah7 extends CharacterStyle {
    public final byte a;

    public ah7(bh7 bh7Var) {
        this.a = (byte) 0;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setTypeface(cn.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(l8c.v0(null, l8c.h6, false));
                textPaint.setAlpha(alpha);
                return;
            case 1:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(l8c.N2.getColor());
                return;
            case 2:
                textPaint.setColor(l8c.i2.linkColor);
                return;
            case 3:
                return;
            default:
                textPaint.setAlpha(128);
                return;
        }
    }

    public ah7(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
