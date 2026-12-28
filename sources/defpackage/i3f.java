package defpackage;

import android.text.TextPaint;
public final class i3f extends h3f {
    public i3f(String str) {
        super(str.replace((char) 8238, ' '), (she) null);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(nm.o());
        textPaint.setUnderlineText(false);
    }
}
