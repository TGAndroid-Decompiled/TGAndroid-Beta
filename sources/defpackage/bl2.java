package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
public final class bl2 extends ReplacementSpan {
    public final byte a;
    public final Object b;

    public bl2(qj9 qj9Var) {
        this.a = (byte) 0;
        this.b = qj9Var;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        switch (this.a) {
            case 0:
                Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
                int i6 = ((fontMetricsInt.ascent + fontMetricsInt.descent) / 2) + i4;
                qj9 qj9Var = (qj9) this.b;
                int i7 = (int) f;
                qj9Var.setBounds(i7, i6 - an.M(12.0f), an.M(24.0f) + i7, an.M(12.0f) + i6);
                qj9Var.setAlpha(paint.getAlpha());
                qj9Var.draw(canvas);
                return;
            case 1:
            case 2:
            case 3:
            default:
                return;
        }
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (fontMetricsInt != null) {
                    Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
                    int i3 = fontMetricsInt2.ascent;
                    int i4 = (fontMetricsInt2.descent + i3) / 2;
                    int z = w50.z(12.0f, i4, i3);
                    fontMetricsInt.top = z;
                    fontMetricsInt.ascent = z;
                    int d = qz6.d(12.0f, i4, fontMetricsInt2.descent);
                    fontMetricsInt.bottom = d;
                    fontMetricsInt.descent = d;
                }
                return an.M(32.0f);
            case 1:
                return ((rg7) obj).y;
            case 2:
                return (int) ((gw7) obj).h2;
            case 3:
                return ((m24) obj).getSize(paint, charSequence, i, i2, fontMetricsInt);
            default:
                return (int) ((gge) obj).m2;
        }
    }

    public bl2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
    }

    private final void b(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
    }

    private final void c(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
    }

    private final void d(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
    }
}
