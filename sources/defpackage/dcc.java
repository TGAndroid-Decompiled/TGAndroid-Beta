package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
public final class dcc extends MetricAffectingSpan {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final byte d;
    public final pqb e;

    public dcc(CharSequence charSequence, int i, int i2, byte b, pqb pqbVar) {
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = b;
        this.e = pqbVar;
    }

    public final void a() {
        hl.g(this.a.subSequence(this.b, this.c).toString());
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setTextSize(hl.M(qia.S0 - 1));
        byte b = this.d;
        if (b == 2) {
            textPaint.setColor(-1);
        } else if (b == 1) {
            textPaint.setColor(xrb.w0(null, xrb.Wc, false));
        } else {
            textPaint.setColor(xrb.w0(null, xrb.Vc, false));
        }
        pqb pqbVar = this.e;
        if (pqbVar != null) {
            pqbVar.a(textPaint);
            return;
        }
        textPaint.setTypeface(Typeface.MONOSPACE);
        textPaint.setUnderlineText(false);
    }

    @Override
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(hl.M(qia.S0 - 1));
        textPaint.setFlags(textPaint.getFlags() | 128);
        pqb pqbVar = this.e;
        if (pqbVar != null) {
            pqbVar.a(textPaint);
        } else {
            textPaint.setTypeface(Typeface.MONOSPACE);
        }
    }
}
