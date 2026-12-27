package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class vm extends CharacterStyle {
    public final boolean a;
    public final int b;
    public final krd c;

    public vm(boolean z, int i, krd krdVar) {
        this.a = z;
        this.b = i;
        this.c = krdVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
        if (this.a) {
            textPaint.setTypeface(an.o());
        }
        textPaint.setColor(ord.u0(this.b, this.c));
    }
}
