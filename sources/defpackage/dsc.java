package defpackage;

import android.text.TextPaint;
public final class dsc extends csc {
    public dsc(String str) {
        super(str.replace((char) 8238, ' '), (v5c) null);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(cn.o());
        textPaint.setUnderlineText(false);
    }
}
