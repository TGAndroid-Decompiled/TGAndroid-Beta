package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class vl extends CharacterStyle {
    public final boolean a;
    public final int b;
    public final ewb c;

    public vl(boolean z, int i, ewb ewbVar) {
        this.a = z;
        this.b = i;
        this.c = ewbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
        if (this.a) {
            textPaint.setTypeface(am.o());
        }
        textPaint.setColor(jwb.w0(this.b, this.c));
    }
}
