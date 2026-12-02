package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
public final class fec extends MetricAffectingSpan {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final byte d;
    public final psb e;

    public fec(CharSequence charSequence, int i, int i2, byte b, psb psbVar) {
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = b;
        this.e = psbVar;
    }

    public final void a() {
        ol.g(this.a.subSequence(this.b, this.c).toString());
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setTextSize(ol.M(mka.R0 - 1));
        byte b = this.d;
        if (b == 2) {
            textPaint.setColor(-1);
        } else if (b == 1) {
            textPaint.setColor(xtb.w0(null, xtb.Wc, false));
        } else {
            textPaint.setColor(xtb.w0(null, xtb.Vc, false));
        }
        psb psbVar = this.e;
        if (psbVar != null) {
            psbVar.a(textPaint);
            return;
        }
        textPaint.setTypeface(Typeface.MONOSPACE);
        textPaint.setUnderlineText(false);
    }

    @Override
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(ol.M(mka.R0 - 1));
        textPaint.setFlags(textPaint.getFlags() | 128);
        psb psbVar = this.e;
        if (psbVar != null) {
            psbVar.a(textPaint);
        } else {
            textPaint.setTypeface(Typeface.MONOSPACE);
        }
    }
}
