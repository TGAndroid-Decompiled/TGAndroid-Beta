package defpackage;

import android.text.TextPaint;
public final class fff extends eff {
    public fff(String str) {
        super(str.replace((char) 8238, ' '), (qte) null);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(pm.o());
        textPaint.setUnderlineText(false);
    }
}
