package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.style.ReplacementSpan;
public final class pac extends ReplacementSpan {
    public final yx3 b;
    public final Paint.FontMetricsInt a = new Paint.FontMetricsInt();
    public float c = 1.0f;

    public pac(yx3 yx3Var) {
        cze.a(yx3Var, "metadata cannot be null");
        this.b = yx3Var;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        px3.a().getClass();
        yx3 yx3Var = this.b;
        hba hbaVar = yx3Var.b;
        Typeface typeface = paint.getTypeface();
        paint.setTypeface((Typeface) hbaVar.d);
        int i6 = yx3Var.a << 1;
        canvas.drawText((char[]) hbaVar.b, i6, 2, f, i4, paint);
        paint.setTypeface(typeface);
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        short s;
        Paint.FontMetricsInt fontMetricsInt2 = this.a;
        paint.getFontMetricsInt(fontMetricsInt2);
        float abs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        yx3 yx3Var = this.b;
        fh7 b = yx3Var.b();
        int a = b.a(14);
        short s2 = 0;
        if (a != 0) {
            s = b.b.getShort(a + b.a);
        } else {
            s = 0;
        }
        this.c = abs / s;
        fh7 b2 = yx3Var.b();
        int a2 = b2.a(14);
        if (a2 != 0) {
            b2.b.getShort(a2 + b2.a);
        }
        fh7 b3 = yx3Var.b();
        int a3 = b3.a(12);
        if (a3 != 0) {
            s2 = b3.b.getShort(a3 + b3.a);
        }
        short s3 = (short) (s2 * this.c);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s3;
    }
}
