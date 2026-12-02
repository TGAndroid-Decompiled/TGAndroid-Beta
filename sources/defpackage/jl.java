package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class jl extends CharacterStyle {
    public final boolean a;
    public final int b;
    public final stb c;

    public jl(boolean z, int i, stb stbVar) {
        this.a = z;
        this.b = i;
        this.c = stbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
        if (this.a) {
            textPaint.setTypeface(ol.o());
        }
        textPaint.setColor(xtb.v0(this.b, this.c));
    }
}
