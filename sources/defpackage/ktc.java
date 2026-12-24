package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
public final class ktc extends MetricAffectingSpan {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final byte d;
    public final c7c e;

    public ktc(CharSequence charSequence, int i, int i2, byte b, c7c c7cVar) {
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = b;
        this.e = c7cVar;
    }

    public final void a() {
        cn.g(this.a.subSequence(this.b, this.c).toString());
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setTextSize(cn.M(yxa.S0 - 1));
        byte b = this.d;
        if (b == 2) {
            textPaint.setColor(-1);
        } else if (b == 1) {
            textPaint.setColor(l8c.v0(null, l8c.Qc, false));
        } else {
            textPaint.setColor(l8c.v0(null, l8c.Pc, false));
        }
        c7c c7cVar = this.e;
        if (c7cVar != null) {
            c7cVar.a(textPaint);
            return;
        }
        textPaint.setTypeface(Typeface.MONOSPACE);
        textPaint.setUnderlineText(false);
    }

    @Override
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(cn.M(yxa.S0 - 1));
        textPaint.setFlags(textPaint.getFlags() | 128);
        c7c c7cVar = this.e;
        if (c7cVar != null) {
            c7cVar.a(textPaint);
        } else {
            textPaint.setTypeface(Typeface.MONOSPACE);
        }
    }
}
