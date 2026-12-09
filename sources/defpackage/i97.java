package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class i97 extends CharacterStyle {
    public final byte a;

    public i97(j97 j97Var) {
        this.a = (byte) 0;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setTypeface(bm.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(nwb.x0(null, nwb.n6, false));
                textPaint.setAlpha(alpha);
                return;
            case 1:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(nwb.T2.getColor());
                return;
            case 2:
                textPaint.setColor(nwb.o2.linkColor);
                return;
            case 3:
                return;
            default:
                textPaint.setAlpha(128);
                return;
        }
    }

    public i97(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
