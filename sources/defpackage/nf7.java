package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class nf7 extends CharacterStyle {
    public final byte a;

    public nf7(of7 of7Var) {
        this.a = (byte) 0;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setTypeface(cm.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(j6c.v0(null, j6c.h6, false));
                textPaint.setAlpha(alpha);
                return;
            case 1:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(j6c.N2.getColor());
                return;
            case 2:
                textPaint.setColor(j6c.i2.linkColor);
                return;
            case 3:
                return;
            default:
                textPaint.setAlpha(128);
                return;
        }
    }

    public nf7(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
