package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class n9b extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final stb b;

    public n9b(int i, stb stbVar) {
        this.a = i;
        this.b = stbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(xtb.v0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
