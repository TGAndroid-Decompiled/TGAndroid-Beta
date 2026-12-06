package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class e87 extends CharacterStyle {
    public final byte a;

    public e87(f87 f87Var) {
        this.a = (byte) 0;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setTypeface(ul.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(svb.x0(null, svb.n6, false));
                textPaint.setAlpha(alpha);
                return;
            case 1:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(svb.T2.getColor());
                return;
            case 2:
                textPaint.setColor(svb.o2.linkColor);
                return;
            case 3:
                return;
            default:
                textPaint.setAlpha(128);
                return;
        }
    }

    public e87(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
