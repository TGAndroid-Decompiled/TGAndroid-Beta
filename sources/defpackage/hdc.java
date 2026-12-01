package defpackage;

import android.text.TextPaint;
public final class hdc extends gdc {
    public hdc(String str) {
        super(str.replace((char) 8238, ' '), (rrb) null);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(gl.o());
        textPaint.setUnderlineText(false);
    }
}
