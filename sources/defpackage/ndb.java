package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class ndb extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final rxb b;

    public ndb(int i, rxb rxbVar) {
        this.a = i;
        this.b = rxbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(vxb.u0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
