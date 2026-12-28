package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class ubb extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final wie b;

    public ubb(int i, wie wieVar) {
        this.a = i;
        this.b = wieVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(aje.u0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
