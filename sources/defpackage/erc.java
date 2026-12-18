package defpackage;

import android.text.TextPaint;
public final class erc extends drc {
    public erc(String str) {
        super(str.replace((char) 8238, ' '), (a5c) null);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(cm.o());
        textPaint.setUnderlineText(false);
    }
}
