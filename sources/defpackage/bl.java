package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class bl extends CharacterStyle {
    public final boolean a;
    public final int b;
    public final kqb c;

    public bl(boolean z, int i, kqb kqbVar) {
        this.a = z;
        this.b = i;
        this.c = kqbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
        if (this.a) {
            textPaint.setTypeface(gl.o());
        }
        textPaint.setColor(pqb.v0(this.b, this.c));
    }
}
