package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class al extends CharacterStyle {
    public final byte a;
    public int b;

    public al() {
        this.a = (byte) 2;
        this.b = 0;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setUnderlineText(false);
                textPaint.setTypeface(pl.o());
                textPaint.setColor(this.b);
                return;
            case 1:
                textPaint.setUnderlineText(false);
                textPaint.setColor(this.b);
                return;
            case 2:
                textPaint.setAlpha((int) ((this.b / 255.0f) * textPaint.getAlpha()));
                return;
            default:
                textPaint.setColor(lvb.p1(textPaint.getAlpha() / 255.0f, this.b));
                return;
        }
    }

    public al(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    public al(byte b, int i, boolean z) {
        this.a = b;
        this.b = i;
    }
}
