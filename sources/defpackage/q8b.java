package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class q8b extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final vsb b;

    public q8b(int i, vsb vsbVar) {
        this.a = i;
        this.b = vsbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(zsb.v0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
