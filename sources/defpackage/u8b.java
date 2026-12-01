package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class u8b extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final atb b;

    public u8b(int i, atb atbVar) {
        this.a = i;
        this.b = atbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(etb.v0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
