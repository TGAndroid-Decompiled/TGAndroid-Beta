package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class ql2 extends CharacterStyle {
    public final String a;
    public final float b;
    public final boolean c;

    public ql2(String str, String str2, boolean z) {
        int length;
        int i;
        this.c = z;
        this.a = str;
        if (str2 == null) {
            length = 0;
        } else {
            length = str2.length();
        }
        kp8 kp8Var = tl2.a;
        if (length > 120) {
            i = 5;
        } else if (length > 50) {
            i = 3;
        } else {
            i = 2;
        }
        this.b = i;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        if (this.c) {
            textPaint.setTextSize(hm.L(rha.S0 - this.b));
        }
        textPaint.setColor(brb.w0(null, brb.Vc, false));
        textPaint.setTypeface(Typeface.MONOSPACE);
        textPaint.setUnderlineText(false);
    }
}
