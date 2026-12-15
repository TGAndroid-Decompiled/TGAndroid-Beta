package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class r97 extends CharacterStyle {
    public final byte a;

    public r97(s97 s97Var) {
        this.a = (byte) 0;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setTypeface(bm.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(vxb.v0(null, vxb.h6, false));
                textPaint.setAlpha(alpha);
                return;
            case 1:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(vxb.N2.getColor());
                return;
            case 2:
                textPaint.setColor(vxb.i2.linkColor);
                return;
            case 3:
                return;
            default:
                textPaint.setAlpha(128);
                return;
        }
    }

    public r97(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
