package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
public final class crc extends MetricAffectingSpan {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final byte d;
    public final a5c e;

    public crc(CharSequence charSequence, int i, int i2, byte b, a5c a5cVar) {
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = b;
        this.e = a5cVar;
    }

    public final void a() {
        cm.g(this.a.subSequence(this.b, this.c).toString());
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setTextSize(cm.M(hwa.S0 - 1));
        byte b = this.d;
        if (b == 2) {
            textPaint.setColor(-1);
        } else if (b == 1) {
            textPaint.setColor(j6c.v0(null, j6c.Qc, false));
        } else {
            textPaint.setColor(j6c.v0(null, j6c.Pc, false));
        }
        a5c a5cVar = this.e;
        if (a5cVar != null) {
            a5cVar.a(textPaint);
            return;
        }
        textPaint.setTypeface(Typeface.MONOSPACE);
        textPaint.setUnderlineText(false);
    }

    @Override
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(cm.M(hwa.S0 - 1));
        textPaint.setFlags(textPaint.getFlags() | 128);
        a5c a5cVar = this.e;
        if (a5cVar != null) {
            a5cVar.a(textPaint);
        } else {
            textPaint.setTypeface(Typeface.MONOSPACE);
        }
    }
}
