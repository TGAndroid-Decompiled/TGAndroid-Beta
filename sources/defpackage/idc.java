package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
public final class idc extends MetricAffectingSpan {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final byte d;
    public final urb e;

    public idc(CharSequence charSequence, int i, int i2, byte b, urb urbVar) {
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = b;
        this.e = urbVar;
    }

    public final void a() {
        gl.g(this.a.subSequence(this.b, this.c).toString());
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setTextSize(gl.M(vja.S0 - 1));
        byte b = this.d;
        if (b == 2) {
            textPaint.setColor(-1);
        } else if (b == 1) {
            textPaint.setColor(ctb.w0(null, ctb.Wc, false));
        } else {
            textPaint.setColor(ctb.w0(null, ctb.Vc, false));
        }
        urb urbVar = this.e;
        if (urbVar != null) {
            urbVar.a(textPaint);
            return;
        }
        textPaint.setTypeface(Typeface.MONOSPACE);
        textPaint.setUnderlineText(false);
    }

    @Override
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(gl.M(vja.S0 - 1));
        textPaint.setFlags(textPaint.getFlags() | 128);
        urb urbVar = this.e;
        if (urbVar != null) {
            urbVar.a(textPaint);
        } else {
            textPaint.setTypeface(Typeface.MONOSPACE);
        }
    }
}
