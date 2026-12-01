package defpackage;

import android.text.TextPaint;
public final class kdc extends jdc {
    public kdc(String str) {
        super(str.replace((char) 8238, ' '), (urb) null);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(gl.o());
        textPaint.setUnderlineText(false);
    }
}
