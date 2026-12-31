package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class ul2 extends CharacterStyle {
    public final byte a;

    public ul2(y67 y67Var) {
        this.a = (byte) 2;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setAlpha((int) (textPaint.getAlpha() * 0.65f));
                return;
            case 1:
                textPaint.baselineShift = Math.round(textPaint.getTextSize() * 0.0375f) + textPaint.baselineShift;
                return;
            case 2:
                textPaint.setTypeface(pm.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(ave.v0(null, ave.h6, false));
                textPaint.setAlpha(alpha);
                return;
            case 3:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(ave.N2.getColor());
                return;
            case 4:
                textPaint.setColor(ave.i2.linkColor);
                return;
            case 5:
                textPaint.setColor(ave.i2.linkColor);
                return;
            case 6:
                return;
            default:
                textPaint.setAlpha(128);
                return;
        }
    }

    public ul2(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
