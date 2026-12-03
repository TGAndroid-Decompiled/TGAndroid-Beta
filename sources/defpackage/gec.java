package defpackage;

import android.text.TextPaint;
public final class gec extends fec {
    public gec(String str) {
        super(str.replace((char) 8238, ' '), (osb) null);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(ol.o());
        textPaint.setUnderlineText(false);
    }
}
