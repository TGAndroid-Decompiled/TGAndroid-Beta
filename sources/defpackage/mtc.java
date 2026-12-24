package defpackage;

import android.text.TextPaint;
public final class mtc extends ltc {
    public mtc(String str) {
        super(str.replace((char) 8238, ' '), (c7c) null);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(cn.o());
        textPaint.setUnderlineText(false);
    }
}
