package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
public final class g3f extends MetricAffectingSpan {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final byte d;
    public final she e;

    public g3f(CharSequence charSequence, int i, int i2, byte b, she sheVar) {
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = b;
        this.e = sheVar;
    }

    public final void a() {
        nm.g(this.a.subSequence(this.b, this.c).toString());
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setTextSize(nm.M(fna.S0 - 1));
        byte b = this.d;
        if (b == 2) {
            textPaint.setColor(-1);
        } else if (b == 1) {
            textPaint.setColor(aje.v0(null, aje.Qc, false));
        } else {
            textPaint.setColor(aje.v0(null, aje.Pc, false));
        }
        she sheVar = this.e;
        if (sheVar != null) {
            sheVar.a(textPaint);
            return;
        }
        textPaint.setTypeface(Typeface.MONOSPACE);
        textPaint.setUnderlineText(false);
    }

    @Override
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(nm.M(fna.S0 - 1));
        textPaint.setFlags(textPaint.getFlags() | 128);
        she sheVar = this.e;
        if (sheVar != null) {
            sheVar.a(textPaint);
        } else {
            textPaint.setTypeface(Typeface.MONOSPACE);
        }
    }
}
