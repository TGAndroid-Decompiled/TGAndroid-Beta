package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
public final class hbc extends MetricAffectingSpan {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final byte d;
    public final spb e;

    public hbc(CharSequence charSequence, int i, int i2, byte b, spb spbVar) {
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = b;
        this.e = spbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setTextSize(hm.L(rha.S0 - 1));
        byte b = this.d;
        if (b == 2) {
            textPaint.setColor(-1);
        } else if (b == 1) {
            textPaint.setColor(brb.w0(null, brb.Wc, false));
        } else {
            textPaint.setColor(brb.w0(null, brb.Vc, false));
        }
        spb spbVar = this.e;
        if (spbVar != null) {
            spbVar.a(textPaint);
            return;
        }
        textPaint.setTypeface(Typeface.MONOSPACE);
        textPaint.setUnderlineText(false);
    }

    @Override
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(hm.L(rha.S0 - 1));
        textPaint.setFlags(textPaint.getFlags() | 128);
        spb spbVar = this.e;
        if (spbVar != null) {
            spbVar.a(textPaint);
        } else {
            textPaint.setTypeface(Typeface.MONOSPACE);
        }
    }
}
