package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class ofb extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final k0c b;

    public ofb(int i, k0c k0cVar) {
        this.a = i;
        this.b = k0cVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(p0c.u0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
