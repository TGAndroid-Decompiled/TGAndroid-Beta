package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class t8b extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final ysb b;

    public t8b(int i, ysb ysbVar) {
        this.a = i;
        this.b = ysbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(ctb.v0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
