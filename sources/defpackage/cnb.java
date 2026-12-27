package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class cnb extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final krd b;

    public cnb(int i, krd krdVar) {
        this.a = i;
        this.b = krdVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(ord.u0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
