package defpackage;

import android.text.TextPaint;
public final class pic extends oic {
    public pic(String str) {
        super(str.replace((char) 8238, ' '), (zwb) null);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(bm.o());
        textPaint.setUnderlineText(false);
    }
}
