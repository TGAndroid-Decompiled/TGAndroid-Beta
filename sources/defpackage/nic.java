package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
public final class nic extends MetricAffectingSpan {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final byte d;
    public final zwb e;

    public nic(CharSequence charSequence, int i, int i2, byte b, zwb zwbVar) {
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = b;
        this.e = zwbVar;
    }

    public final void a() {
        bm.g(this.a.subSequence(this.b, this.c).toString());
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setTextSize(bm.M(joa.S0 - 1));
        byte b = this.d;
        if (b == 2) {
            textPaint.setColor(-1);
        } else if (b == 1) {
            textPaint.setColor(gyb.v0(null, gyb.Qc, false));
        } else {
            textPaint.setColor(gyb.v0(null, gyb.Pc, false));
        }
        zwb zwbVar = this.e;
        if (zwbVar != null) {
            zwbVar.a(textPaint);
            return;
        }
        textPaint.setTypeface(Typeface.MONOSPACE);
        textPaint.setUnderlineText(false);
    }

    @Override
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(bm.M(joa.S0 - 1));
        textPaint.setFlags(textPaint.getFlags() | 128);
        zwb zwbVar = this.e;
        if (zwbVar != null) {
            zwbVar.a(textPaint);
        } else {
            textPaint.setTypeface(Typeface.MONOSPACE);
        }
    }
}
