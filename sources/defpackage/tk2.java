package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class tk2 extends CharacterStyle {
    public final String a;
    public final String b;
    public final float c;
    public final boolean d;

    public tk2(String str, String str2, boolean z) {
        int length;
        int i;
        this.d = z;
        this.a = str;
        this.b = str2;
        if (str2 == null) {
            length = 0;
        } else {
            length = str2.length();
        }
        jq8 jq8Var = wk2.a;
        if (length > 120) {
            i = 5;
        } else if (length > 50) {
            i = 3;
        } else {
            i = 2;
        }
        this.c = i;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        if (this.d) {
            textPaint.setTextSize(hl.M(qia.S0 - this.c));
        }
        textPaint.setColor(xrb.w0(null, xrb.Vc, false));
        textPaint.setTypeface(Typeface.MONOSPACE);
        textPaint.setUnderlineText(false);
    }
}
