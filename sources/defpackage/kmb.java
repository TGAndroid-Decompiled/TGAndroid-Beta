package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class kmb extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final z6c b;

    public kmb(int i, z6c z6cVar) {
        this.a = i;
        this.b = z6cVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(d7c.u0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
