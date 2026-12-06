package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class jbb extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final nvb b;

    public jbb(int i, nvb nvbVar) {
        this.a = i;
        this.b = nvbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(svb.w0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
