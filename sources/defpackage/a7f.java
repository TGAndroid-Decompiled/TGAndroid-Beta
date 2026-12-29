package defpackage;

import android.text.TextPaint;
public final class a7f extends z6f {
    public a7f(String str) {
        super(str.replace((char) 8238, ' '), (oke) null);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(nm.o());
        textPaint.setUnderlineText(false);
    }
}
