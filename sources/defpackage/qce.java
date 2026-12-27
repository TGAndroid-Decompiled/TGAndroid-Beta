package defpackage;

import android.text.TextPaint;
public final class qce extends pce {
    public qce(String str) {
        super(str.replace((char) 8238, ' '), (gqd) null);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(an.o());
        textPaint.setUnderlineText(false);
    }
}
