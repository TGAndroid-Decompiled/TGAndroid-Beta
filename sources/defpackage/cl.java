package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class cl extends CharacterStyle {
    public final boolean a;
    public final int b;
    public final trb c;

    public cl(boolean z, int i, trb trbVar) {
        this.a = z;
        this.b = i;
        this.c = trbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
        if (this.a) {
            textPaint.setTypeface(hl.o());
        }
        textPaint.setColor(xrb.v0(this.b, this.c));
    }
}
