package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class p6b extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final wqb b;

    public p6b(int i, wqb wqbVar) {
        this.a = i;
        this.b = wqbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(brb.v0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
