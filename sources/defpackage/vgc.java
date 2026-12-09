package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
public final class vgc extends MetricAffectingSpan {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final byte d;
    public final fvb e;

    public vgc(CharSequence charSequence, int i, int i2, byte b, fvb fvbVar) {
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = b;
        this.e = fvbVar;
    }

    public final void a() {
        bm.g(this.a.subSequence(this.b, this.c).toString());
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setTextSize(bm.M(bna.R0 - 1));
        byte b = this.d;
        if (b == 2) {
            textPaint.setColor(-1);
        } else if (b == 1) {
            textPaint.setColor(nwb.x0(null, nwb.Wc, false));
        } else {
            textPaint.setColor(nwb.x0(null, nwb.Vc, false));
        }
        fvb fvbVar = this.e;
        if (fvbVar != null) {
            fvbVar.a(textPaint);
            return;
        }
        textPaint.setTypeface(Typeface.MONOSPACE);
        textPaint.setUnderlineText(false);
    }

    @Override
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(bm.M(bna.R0 - 1));
        textPaint.setFlags(textPaint.getFlags() | 128);
        fvb fvbVar = this.e;
        if (fvbVar != null) {
            fvbVar.a(textPaint);
        } else {
            textPaint.setTypeface(Typeface.MONOSPACE);
        }
    }
}
