package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class jnb extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final h8c b;

    public jnb(int i, h8c h8cVar) {
        this.a = i;
        this.b = h8cVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(l8c.u0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
