package defpackage;

import android.text.TextPaint;
public final class hec extends gec {
    public hec(String str) {
        super(str.replace((char) 8238, ' '), (psb) null);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(ol.o());
        textPaint.setUnderlineText(false);
    }
}
