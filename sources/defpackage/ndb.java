package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class ndb extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final ule b;

    public ndb(int i, ule uleVar) {
        this.a = i;
        this.b = uleVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(yle.u0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
