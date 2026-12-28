package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class im extends CharacterStyle {
    public final boolean a;
    public final int b;
    public final wie c;

    public im(boolean z, int i, wie wieVar) {
        this.a = z;
        this.b = i;
        this.c = wieVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
        if (this.a) {
            textPaint.setTypeface(nm.o());
        }
        textPaint.setColor(aje.u0(this.b, this.c));
    }
}
