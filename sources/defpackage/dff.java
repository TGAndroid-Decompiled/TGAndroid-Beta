package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
public final class dff extends MetricAffectingSpan {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final byte d;
    public final qte e;

    public dff(CharSequence charSequence, int i, int i2, byte b, qte qteVar) {
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = b;
        this.e = qteVar;
    }

    public final void a() {
        pm.g(this.a.subSequence(this.b, this.c).toString());
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setTextSize(pm.M(oia.S0 - 1));
        byte b = this.d;
        if (b == 2) {
            textPaint.setColor(-1);
        } else if (b == 1) {
            textPaint.setColor(ave.v0(null, ave.Qc, false));
        } else {
            textPaint.setColor(ave.v0(null, ave.Pc, false));
        }
        qte qteVar = this.e;
        if (qteVar != null) {
            qteVar.a(textPaint);
            return;
        }
        textPaint.setTypeface(Typeface.MONOSPACE);
        textPaint.setUnderlineText(false);
    }

    @Override
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(pm.M(oia.S0 - 1));
        textPaint.setFlags(textPaint.getFlags() | 128);
        qte qteVar = this.e;
        if (qteVar != null) {
            qteVar.a(textPaint);
        } else {
            textPaint.setTypeface(Typeface.MONOSPACE);
        }
    }
}
