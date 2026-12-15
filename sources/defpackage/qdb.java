package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class qdb extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final yxb b;

    public qdb(int i, yxb yxbVar) {
        this.a = i;
        this.b = yxbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(cyb.u0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
