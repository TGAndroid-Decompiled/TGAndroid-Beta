package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
public final class jgc extends MetricAffectingSpan {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final byte d;
    public final bvb e;

    public jgc(CharSequence charSequence, int i, int i2, byte b, bvb bvbVar) {
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = b;
        this.e = bvbVar;
    }

    public final void a() {
        am.g(this.a.subSequence(this.b, this.c).toString());
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setTextSize(am.M(uma.R0 - 1));
        byte b = this.d;
        if (b == 2) {
            textPaint.setColor(-1);
        } else if (b == 1) {
            textPaint.setColor(jwb.x0(null, jwb.Wc, false));
        } else {
            textPaint.setColor(jwb.x0(null, jwb.Vc, false));
        }
        bvb bvbVar = this.e;
        if (bvbVar != null) {
            bvbVar.a(textPaint);
            return;
        }
        textPaint.setTypeface(Typeface.MONOSPACE);
        textPaint.setUnderlineText(false);
    }

    @Override
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(am.M(uma.R0 - 1));
        textPaint.setFlags(textPaint.getFlags() | 128);
        bvb bvbVar = this.e;
        if (bvbVar != null) {
            bvbVar.a(textPaint);
        } else {
            textPaint.setTypeface(Typeface.MONOSPACE);
        }
    }
}
