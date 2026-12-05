package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
public final class ufc extends MetricAffectingSpan {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final byte d;
    public final cub e;

    public ufc(CharSequence charSequence, int i, int i2, byte b, cub cubVar) {
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = b;
        this.e = cubVar;
    }

    public final void a() {
        pl.g(this.a.subSequence(this.b, this.c).toString());
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setTextSize(pl.M(tla.R0 - 1));
        byte b = this.d;
        if (b == 2) {
            textPaint.setColor(-1);
        } else if (b == 1) {
            textPaint.setColor(lvb.w0(null, lvb.Wc, false));
        } else {
            textPaint.setColor(lvb.w0(null, lvb.Vc, false));
        }
        cub cubVar = this.e;
        if (cubVar != null) {
            cubVar.a(textPaint);
            return;
        }
        textPaint.setTypeface(Typeface.MONOSPACE);
        textPaint.setUnderlineText(false);
    }

    @Override
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(pl.M(tla.R0 - 1));
        textPaint.setFlags(textPaint.getFlags() | 128);
        cub cubVar = this.e;
        if (cubVar != null) {
            cubVar.a(textPaint);
        } else {
            textPaint.setTypeface(Typeface.MONOSPACE);
        }
    }
}
