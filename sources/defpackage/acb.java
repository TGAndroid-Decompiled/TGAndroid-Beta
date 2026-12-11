package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class acb extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final ewb b;

    public acb(int i, ewb ewbVar) {
        this.a = i;
        this.b = ewbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(jwb.w0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
