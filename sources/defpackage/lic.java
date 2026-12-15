package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
public final class lic extends MetricAffectingSpan {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final byte d;
    public final xwb e;

    public lic(CharSequence charSequence, int i, int i2, byte b, xwb xwbVar) {
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = b;
        this.e = xwbVar;
    }

    public final void a() {
        bm.g(this.a.subSequence(this.b, this.c).toString());
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setTextSize(bm.M(hoa.S0 - 1));
        byte b = this.d;
        if (b == 2) {
            textPaint.setColor(-1);
        } else if (b == 1) {
            textPaint.setColor(eyb.v0(null, eyb.Qc, false));
        } else {
            textPaint.setColor(eyb.v0(null, eyb.Pc, false));
        }
        xwb xwbVar = this.e;
        if (xwbVar != null) {
            xwbVar.a(textPaint);
            return;
        }
        textPaint.setTypeface(Typeface.MONOSPACE);
        textPaint.setUnderlineText(false);
    }

    @Override
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(bm.M(hoa.S0 - 1));
        textPaint.setFlags(textPaint.getFlags() | 128);
        xwb xwbVar = this.e;
        if (xwbVar != null) {
            xwbVar.a(textPaint);
        } else {
            textPaint.setTypeface(Typeface.MONOSPACE);
        }
    }
}
