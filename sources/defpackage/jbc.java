package defpackage;

import android.text.TextPaint;
public final class jbc extends ibc {
    public jbc(String str) {
        super(str.replace((char) 8238, ' '), (spb) null);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(hm.o());
        textPaint.setUnderlineText(false);
    }
}
