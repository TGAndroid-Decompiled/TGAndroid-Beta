package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class i6b extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final kqb b;

    public i6b(int i, kqb kqbVar) {
        this.a = i;
        this.b = kqbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(pqb.v0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
