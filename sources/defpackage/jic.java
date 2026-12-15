package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
public final class jic extends MetricAffectingSpan {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final byte d;
    public final vwb e;

    public jic(CharSequence charSequence, int i, int i2, byte b, vwb vwbVar) {
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = b;
        this.e = vwbVar;
    }

    public final void a() {
        bm.g(this.a.subSequence(this.b, this.c).toString());
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setTextSize(bm.M(goa.S0 - 1));
        byte b = this.d;
        if (b == 2) {
            textPaint.setColor(-1);
        } else if (b == 1) {
            textPaint.setColor(cyb.v0(null, cyb.Qc, false));
        } else {
            textPaint.setColor(cyb.v0(null, cyb.Pc, false));
        }
        vwb vwbVar = this.e;
        if (vwbVar != null) {
            vwbVar.a(textPaint);
            return;
        }
        textPaint.setTypeface(Typeface.MONOSPACE);
        textPaint.setUnderlineText(false);
    }

    @Override
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(bm.M(goa.S0 - 1));
        textPaint.setFlags(textPaint.getFlags() | 128);
        vwb vwbVar = this.e;
        if (vwbVar != null) {
            vwbVar.a(textPaint);
        } else {
            textPaint.setTypeface(Typeface.MONOSPACE);
        }
    }
}
