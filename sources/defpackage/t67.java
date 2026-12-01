package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class t67 extends CharacterStyle {
    public final byte a;

    public t67(u67 u67Var) {
        this.a = (byte) 0;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setTypeface(gl.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(etb.w0(null, etb.n6, false));
                textPaint.setAlpha(alpha);
                return;
            case 1:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(etb.T2.getColor());
                return;
            case 2:
                textPaint.setColor(etb.o2.linkColor);
                return;
            case 3:
                return;
            default:
                textPaint.setAlpha(128);
                return;
        }
    }

    public t67(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
