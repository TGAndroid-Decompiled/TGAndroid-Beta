package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
public final class oce extends MetricAffectingSpan {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final byte d;
    public final gqd e;

    public oce(CharSequence charSequence, int i, int i2, byte b, gqd gqdVar) {
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = b;
        this.e = gqdVar;
    }

    public final void a() {
        an.g(this.a.subSequence(this.b, this.c).toString());
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setTextSize(an.M(pxa.S0 - 1));
        byte b = this.d;
        if (b == 2) {
            textPaint.setColor(-1);
        } else if (b == 1) {
            textPaint.setColor(ord.v0(null, ord.Qc, false));
        } else {
            textPaint.setColor(ord.v0(null, ord.Pc, false));
        }
        gqd gqdVar = this.e;
        if (gqdVar != null) {
            gqdVar.a(textPaint);
            return;
        }
        textPaint.setTypeface(Typeface.MONOSPACE);
        textPaint.setUnderlineText(false);
    }

    @Override
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(an.M(pxa.S0 - 1));
        textPaint.setFlags(textPaint.getFlags() | 128);
        gqd gqdVar = this.e;
        if (gqdVar != null) {
            gqdVar.a(textPaint);
        } else {
            textPaint.setTypeface(Typeface.MONOSPACE);
        }
    }
}
