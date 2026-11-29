package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class cm extends CharacterStyle {
    public final boolean a;
    public final int b;
    public final wqb c;

    public cm(boolean z, int i, wqb wqbVar) {
        this.a = z;
        this.b = i;
        this.c = wqbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
        if (this.a) {
            textPaint.setTypeface(hm.o());
        }
        textPaint.setColor(brb.v0(this.b, this.c));
    }
}
