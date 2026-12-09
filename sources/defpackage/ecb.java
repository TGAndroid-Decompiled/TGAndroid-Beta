package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class ecb extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final iwb b;

    public ecb(int i, iwb iwbVar) {
        this.a = i;
        this.b = iwbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(nwb.w0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
