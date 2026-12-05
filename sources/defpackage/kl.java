package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class kl extends CharacterStyle {
    public final boolean a;
    public final int b;
    public final hvb c;

    public kl(boolean z, int i, hvb hvbVar) {
        this.a = z;
        this.b = i;
        this.c = hvbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
        if (this.a) {
            textPaint.setTypeface(pl.o());
        }
        textPaint.setColor(lvb.v0(this.b, this.c));
    }
}
