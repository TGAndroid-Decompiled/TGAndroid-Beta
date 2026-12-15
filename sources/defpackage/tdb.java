package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class tdb extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final cyb b;

    public tdb(int i, cyb cybVar) {
        this.a = i;
        this.b = cybVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(gyb.u0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
