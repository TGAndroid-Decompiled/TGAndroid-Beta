package defpackage;

import android.text.TextPaint;
public final class mdc extends ldc {
    public mdc(String str) {
        super(str.replace((char) 8238, ' '), (wrb) null);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(gl.o());
        textPaint.setUnderlineText(false);
    }
}
