package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class u67 extends CharacterStyle {
    public final byte a;

    public u67(v67 v67Var) {
        this.a = (byte) 0;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setTypeface(gl.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(ctb.w0(null, ctb.n6, false));
                textPaint.setAlpha(alpha);
                return;
            case 1:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(ctb.T2.getColor());
                return;
            case 2:
                textPaint.setColor(ctb.o2.linkColor);
                return;
            case 3:
                return;
            default:
                textPaint.setAlpha(128);
                return;
        }
    }

    public u67(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
