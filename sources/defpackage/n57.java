package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class n57 extends CharacterStyle {
    public final byte a;

    public n57(o57 o57Var) {
        this.a = (byte) 0;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setTypeface(hm.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(brb.w0(null, brb.n6, false));
                textPaint.setAlpha(alpha);
                return;
            case 1:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(brb.T2.getColor());
                return;
            case 2:
                textPaint.setColor(brb.o2.linkColor);
                return;
            case 3:
                return;
            default:
                textPaint.setAlpha(128);
                return;
        }
    }

    public n57(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
