package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
public final class d98 extends ReplacementSpan {
    public final byte a;
    public int b;
    public final Object c;

    public d98(int i) {
        this.a = (byte) 1;
        Paint paint = new Paint(1);
        this.c = paint;
        this.b = i;
        paint.setColor(wtb.p1(0.3f, wtb.w0(null, wtb.ee, false)));
    }

    public final void a(int i) {
        a98 a98Var = (a98) this.c;
        if (a98Var != null) {
            a98Var.a = i / 2.0f;
            a98Var.d();
            this.b = i;
        }
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                a98 a98Var = (a98) obj;
                if (a98Var != null) {
                    int i6 = (i3 + i5) / 2;
                    int i7 = this.b;
                    a98Var.setBounds((int) (ol.M(3.0f) + f), i6 - this.b, (int) (f + ol.M(5.0f) + i7), i6 + i7);
                    a98Var.draw(canvas);
                    return;
                }
                return;
            default:
                float M = ((i3 + i5) / 2.0f) + ol.M(1.33f);
                RectF rectF = ol.P;
                float M2 = ol.M(6.66f) / 2.0f;
                rectF.set(f, M - M2, this.b + f, M + M2);
                Paint paint2 = (Paint) obj;
                paint2.setColor(wtb.p1(0.3f, wtb.w0(null, wtb.ee, false)));
                canvas.drawRoundRect(rectF, M2, M2, paint2);
                return;
        }
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        switch (this.a) {
            case 0:
                return ol.M(3.0f) + ol.M(3.0f) + this.b;
            default:
                return this.b;
        }
    }

    public d98(boolean z, int i, int i2) {
        this.a = (byte) 0;
        this.b = ol.M(21.0f);
        this.c = z ? a98.c(i, i2) : a98.a(i, i2);
    }
}
