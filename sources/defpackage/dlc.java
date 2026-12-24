package defpackage;

import android.text.TextPaint;
public final class dlc extends clc {
    public dlc(String str) {
        super(str.replace((char) 8238, ' '), (gzb) null);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(bm.o());
        textPaint.setUnderlineText(false);
    }
}
