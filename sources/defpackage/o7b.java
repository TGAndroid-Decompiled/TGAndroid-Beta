package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class o7b extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final trb b;

    public o7b(int i, trb trbVar) {
        this.a = i;
        this.b = trbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(xrb.v0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
