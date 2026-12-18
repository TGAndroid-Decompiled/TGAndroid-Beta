package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
public final class nj8 extends ReplacementSpan {
    public final byte a;
    public int b;
    public final Object c;

    public nj8(int i) {
        this.a = (byte) 1;
        Paint paint = new Paint(1);
        this.c = paint;
        this.b = i;
        paint.setColor(j6c.p1(0.3f, j6c.v0(null, j6c.Yd, false)));
    }

    public final void a(int i) {
        kj8 kj8Var = (kj8) this.c;
        if (kj8Var != null) {
            kj8Var.a = i / 2.0f;
            kj8Var.d();
            this.b = i;
        }
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                kj8 kj8Var = (kj8) obj;
                if (kj8Var != null) {
                    int i6 = (i3 + i5) / 2;
                    int i7 = this.b;
                    kj8Var.setBounds((int) (cm.M(3.0f) + f), i6 - this.b, (int) (f + cm.M(5.0f) + i7), i6 + i7);
                    kj8Var.draw(canvas);
                    return;
                }
                return;
            default:
                float M = ((i3 + i5) / 2.0f) + cm.M(1.33f);
                RectF rectF = cm.P;
                float M2 = cm.M(6.66f) / 2.0f;
                rectF.set(f, M - M2, this.b + f, M + M2);
                Paint paint2 = (Paint) obj;
                paint2.setColor(j6c.p1(0.3f, j6c.v0(null, j6c.Yd, false)));
                canvas.drawRoundRect(rectF, M2, M2, paint2);
                return;
        }
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        switch (this.a) {
            case 0:
                return cm.M(3.0f) + cm.M(3.0f) + this.b;
            default:
                return this.b;
        }
    }

    public nj8(boolean z, int i, int i2) {
        this.a = (byte) 0;
        this.b = cm.M(21.0f);
        this.c = z ? kj8.c(i, i2) : kj8.a(i, i2);
    }
}
