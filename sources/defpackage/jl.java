package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class jl extends CharacterStyle {
    public final boolean a;
    public final int b;
    public final rtb c;

    public jl(boolean z, int i, rtb rtbVar) {
        this.a = z;
        this.b = i;
        this.c = rtbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
        if (this.a) {
            textPaint.setTypeface(ol.o());
        }
        textPaint.setColor(wtb.v0(this.b, this.c));
    }
}
