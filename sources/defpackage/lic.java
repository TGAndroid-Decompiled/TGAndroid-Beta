package defpackage;

import android.text.TextPaint;
public final class lic extends kic {
    public lic(String str) {
        super(str.replace((char) 8238, ' '), (vwb) null);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(bm.o());
        textPaint.setUnderlineText(false);
    }
}
