package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
public final class hk2 extends ReplacementSpan {
    public final byte a;
    public final Object b;

    public hk2(bi9 bi9Var) {
        this.a = (byte) 0;
        this.b = bi9Var;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        switch (this.a) {
            case 0:
                Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
                int i6 = ((fontMetricsInt.ascent + fontMetricsInt.descent) / 2) + i4;
                bi9 bi9Var = (bi9) this.b;
                int i7 = (int) f;
                bi9Var.setBounds(i7, i6 - cm.M(12.0f), cm.M(24.0f) + i7, cm.M(12.0f) + i6);
                bi9Var.setAlpha(paint.getAlpha());
                bi9Var.draw(canvas);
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
                    int z = y40.z(12.0f, i4, i3);
                    fontMetricsInt.top = z;
                    fontMetricsInt.ascent = z;
                    int c = ny6.c(12.0f, i4, fontMetricsInt2.descent);
                    fontMetricsInt.bottom = c;
                    fontMetricsInt.descent = c;
                }
                return cm.M(32.0f);
            case 1:
                return ((of7) obj).y;
            case 2:
                return (int) ((zu7) obj).h2;
            case 3:
                return ((j14) obj).getSize(paint, charSequence, i, i2, fontMetricsInt);
            default:
                return (int) ((tuc) obj).m2;
        }
    }

    public hk2(Object obj, byte b) {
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
