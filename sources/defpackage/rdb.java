package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class rdb extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final ayb b;

    public rdb(int i, ayb aybVar) {
        this.a = i;
        this.b = aybVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(eyb.u0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
