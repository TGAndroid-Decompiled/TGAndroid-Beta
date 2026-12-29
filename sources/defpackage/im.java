package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class im extends CharacterStyle {
    public final boolean a;
    public final int b;
    public final ule c;

    public im(boolean z, int i, ule uleVar) {
        this.a = z;
        this.b = i;
        this.c = uleVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
        if (this.a) {
            textPaint.setTypeface(nm.o());
        }
        textPaint.setColor(yle.u0(this.b, this.c));
    }
}
