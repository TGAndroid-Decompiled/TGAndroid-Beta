package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
public final class bgc extends MetricAffectingSpan {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final byte d;
    public final jub e;

    public bgc(CharSequence charSequence, int i, int i2, byte b, jub jubVar) {
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = b;
        this.e = jubVar;
    }

    public final void a() {
        ul.g(this.a.subSequence(this.b, this.c).toString());
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setTextSize(ul.M(fma.R0 - 1));
        byte b = this.d;
        if (b == 2) {
            textPaint.setColor(-1);
        } else if (b == 1) {
            textPaint.setColor(svb.x0(null, svb.Wc, false));
        } else {
            textPaint.setColor(svb.x0(null, svb.Vc, false));
        }
        jub jubVar = this.e;
        if (jubVar != null) {
            jubVar.a(textPaint);
            return;
        }
        textPaint.setTypeface(Typeface.MONOSPACE);
        textPaint.setUnderlineText(false);
    }

    @Override
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(ul.M(fma.R0 - 1));
        textPaint.setFlags(textPaint.getFlags() | 128);
        jub jubVar = this.e;
        if (jubVar != null) {
            jubVar.a(textPaint);
        } else {
            textPaint.setTypeface(Typeface.MONOSPACE);
        }
    }
}
