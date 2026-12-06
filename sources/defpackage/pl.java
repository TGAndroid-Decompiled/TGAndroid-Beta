package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class pl extends CharacterStyle {
    public final boolean a;
    public final int b;
    public final nvb c;

    public pl(boolean z, int i, nvb nvbVar) {
        this.a = z;
        this.b = i;
        this.c = nvbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
        if (this.a) {
            textPaint.setTypeface(ul.o());
        }
        textPaint.setColor(svb.w0(this.b, this.c));
    }
}
