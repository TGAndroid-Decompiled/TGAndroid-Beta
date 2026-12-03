package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.LeadingMarginSpan;
import android.text.style.LineHeightSpan;
import android.text.style.MetricAffectingSpan;
public final class jc4 extends MetricAffectingSpan implements LeadingMarginSpan, LineHeightSpan {
    public final am2 a;
    public final boolean b;
    public final boolean c;
    public final r87 d;

    public jc4(am2 am2Var, boolean z, boolean z2, boolean z3, TextPaint textPaint) {
        r87 r87Var = new r87();
        this.d = r87Var;
        this.a = am2Var;
        this.b = z;
        this.c = z2;
        r87Var.p(am2Var.a, z3);
        TextPaint textPaint2 = new TextPaint(textPaint);
        a(textPaint2);
        r87Var.e = StaticLayout.Builder.obtain("M", 0, 1, textPaint2, pl.M(100.0f)).setIncludePad(false).build();
    }

    public final void a(TextPaint textPaint) {
        textPaint.setTextSize(pl.M(mka.R0 - this.a.c));
        textPaint.setTypeface(Typeface.MONOSPACE);
    }

    public final int b() {
        int M;
        int M2 = pl.M(12.0f);
        if (this.c) {
            M = 0;
        } else {
            M = pl.M(8.0f);
        }
        return M2 + M;
    }

    public final int c() {
        int M;
        int i = this.d.i();
        if (this.b) {
            M = 0;
        } else {
            M = pl.M(8.0f);
        }
        return i + M;
    }

    @Override
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            if (i <= spanned.getSpanStart(this)) {
                fontMetricsInt.ascent -= c();
                fontMetricsInt.top -= c();
            }
            if (i2 >= spanned.getSpanEnd(this)) {
                fontMetricsInt.descent = b() + fontMetricsInt.descent;
                fontMetricsInt.bottom = b() + fontMetricsInt.bottom;
            }
        }
    }

    @Override
    public final int getLeadingMargin(boolean z) {
        return pl.M(14.0f);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        a(textPaint);
    }

    @Override
    public final void updateMeasureState(TextPaint textPaint) {
        a(textPaint);
    }

    @Override
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
    }
}
