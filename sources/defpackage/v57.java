package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class v57 extends CharacterStyle {
    public final byte a;

    public v57(w57 w57Var) {
        this.a = (byte) 0;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setTypeface(hl.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(xrb.w0(null, xrb.n6, false));
                textPaint.setAlpha(alpha);
                return;
            case 1:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(xrb.T2.getColor());
                return;
            case 2:
                textPaint.setColor(xrb.o2.linkColor);
                return;
            case 3:
                return;
            default:
                textPaint.setAlpha(128);
                return;
        }
    }

    public v57(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
