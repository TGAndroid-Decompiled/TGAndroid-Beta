package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class m6b extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final wue b;

    public m6b(int i, wue wueVar) {
        this.a = i;
        this.b = wueVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(ave.u0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
