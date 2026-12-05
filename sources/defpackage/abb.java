package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class abb extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final hvb b;

    public abb(int i, hvb hvbVar) {
        this.a = i;
        this.b = hvbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(lvb.v0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
