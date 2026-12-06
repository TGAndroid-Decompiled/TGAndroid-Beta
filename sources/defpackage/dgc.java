package defpackage;

import android.text.TextPaint;
public final class dgc extends cgc {
    public dgc(String str) {
        super(str.replace((char) 8238, ' '), (jub) null);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(ul.o());
        textPaint.setUnderlineText(false);
    }
}
