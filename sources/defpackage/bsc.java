package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
public final class bsc extends MetricAffectingSpan {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final byte d;
    public final v5c e;

    public bsc(CharSequence charSequence, int i, int i2, byte b, v5c v5cVar) {
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = b;
        this.e = v5cVar;
    }

    public final void a() {
        cn.g(this.a.subSequence(this.b, this.c).toString());
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setTextSize(cn.M(xwa.S0 - 1));
        byte b = this.d;
        if (b == 2) {
            textPaint.setColor(-1);
        } else if (b == 1) {
            textPaint.setColor(d7c.v0(null, d7c.Qc, false));
        } else {
            textPaint.setColor(d7c.v0(null, d7c.Pc, false));
        }
        v5c v5cVar = this.e;
        if (v5cVar != null) {
            v5cVar.a(textPaint);
            return;
        }
        textPaint.setTypeface(Typeface.MONOSPACE);
        textPaint.setUnderlineText(false);
    }

    @Override
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(cn.M(xwa.S0 - 1));
        textPaint.setFlags(textPaint.getFlags() | 128);
        v5c v5cVar = this.e;
        if (v5cVar != null) {
            v5cVar.a(textPaint);
        } else {
            textPaint.setTypeface(Typeface.MONOSPACE);
        }
    }
}
