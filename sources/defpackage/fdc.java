package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
public final class fdc extends MetricAffectingSpan {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final byte d;
    public final rrb e;

    public fdc(CharSequence charSequence, int i, int i2, byte b, rrb rrbVar) {
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = b;
        this.e = rrbVar;
    }

    public final void a() {
        gl.g(this.a.subSequence(this.b, this.c).toString());
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setTextSize(gl.M(sja.S0 - 1));
        byte b = this.d;
        if (b == 2) {
            textPaint.setColor(-1);
        } else if (b == 1) {
            textPaint.setColor(zsb.w0(null, zsb.Wc, false));
        } else {
            textPaint.setColor(zsb.w0(null, zsb.Vc, false));
        }
        rrb rrbVar = this.e;
        if (rrbVar != null) {
            rrbVar.a(textPaint);
            return;
        }
        textPaint.setTypeface(Typeface.MONOSPACE);
        textPaint.setUnderlineText(false);
    }

    @Override
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(gl.M(sja.S0 - 1));
        textPaint.setFlags(textPaint.getFlags() | 128);
        rrb rrbVar = this.e;
        if (rrbVar != null) {
            rrbVar.a(textPaint);
        } else {
            textPaint.setTypeface(Typeface.MONOSPACE);
        }
    }
}
