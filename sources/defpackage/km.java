package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class km extends CharacterStyle {
    public final boolean a;
    public final int b;
    public final wue c;

    public km(boolean z, int i, wue wueVar) {
        this.a = z;
        this.b = i;
        this.c = wueVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
        if (this.a) {
            textPaint.setTypeface(pm.o());
        }
        textPaint.setColor(ave.u0(this.b, this.c));
    }
}
