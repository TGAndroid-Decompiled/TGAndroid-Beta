package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class llb extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final f6c b;

    public llb(int i, f6c f6cVar) {
        this.a = i;
        this.b = f6cVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(j6c.u0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
