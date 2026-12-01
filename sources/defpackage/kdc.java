package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
public final class kdc extends MetricAffectingSpan {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final byte d;
    public final wrb e;

    public kdc(CharSequence charSequence, int i, int i2, byte b, wrb wrbVar) {
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = b;
        this.e = wrbVar;
    }

    public final void a() {
        gl.g(this.a.subSequence(this.b, this.c).toString());
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setTextSize(gl.M(wja.S0 - 1));
        byte b = this.d;
        if (b == 2) {
            textPaint.setColor(-1);
        } else if (b == 1) {
            textPaint.setColor(etb.w0(null, etb.Wc, false));
        } else {
            textPaint.setColor(etb.w0(null, etb.Vc, false));
        }
        wrb wrbVar = this.e;
        if (wrbVar != null) {
            wrbVar.a(textPaint);
            return;
        }
        textPaint.setTypeface(Typeface.MONOSPACE);
        textPaint.setUnderlineText(false);
    }

    @Override
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(gl.M(wja.S0 - 1));
        textPaint.setFlags(textPaint.getFlags() | 128);
        wrb wrbVar = this.e;
        if (wrbVar != null) {
            wrbVar.a(textPaint);
        } else {
            textPaint.setTypeface(Typeface.MONOSPACE);
        }
    }
}
