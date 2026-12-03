package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class m9b extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final rtb b;

    public m9b(int i, rtb rtbVar) {
        this.a = i;
        this.b = rtbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(wtb.v0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
