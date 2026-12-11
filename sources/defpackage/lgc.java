package defpackage;

import android.text.TextPaint;
public final class lgc extends kgc {
    public lgc(String str) {
        super(str.replace((char) 8238, ' '), (bvb) null);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(am.o());
        textPaint.setUnderlineText(false);
    }
}
