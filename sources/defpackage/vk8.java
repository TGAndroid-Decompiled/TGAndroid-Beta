package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
public final class vk8 extends ReplacementSpan {
    public final byte a;
    public int b;
    public final Object c;

    public vk8(int i) {
        this.a = (byte) 1;
        Paint paint = new Paint(1);
        this.c = paint;
        this.b = i;
        paint.setColor(ord.q1(0.3f, ord.v0(null, ord.Yd, false)));
    }

    public final void a(int i) {
        sk8 sk8Var = (sk8) this.c;
        if (sk8Var != null) {
            sk8Var.a = i / 2.0f;
            sk8Var.d();
            this.b = i;
        }
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                sk8 sk8Var = (sk8) obj;
                if (sk8Var != null) {
                    int i6 = (i3 + i5) / 2;
                    int i7 = this.b;
                    sk8Var.setBounds((int) (an.M(3.0f) + f), i6 - this.b, (int) (f + an.M(5.0f) + i7), i6 + i7);
                    sk8Var.draw(canvas);
                    return;
                }
                return;
            default:
                float M = ((i3 + i5) / 2.0f) + an.M(1.33f);
                RectF rectF = an.P;
                float M2 = an.M(6.66f) / 2.0f;
                rectF.set(f, M - M2, this.b + f, M + M2);
                Paint paint2 = (Paint) obj;
                paint2.setColor(ord.q1(0.3f, ord.v0(null, ord.Yd, false)));
                canvas.drawRoundRect(rectF, M2, M2, paint2);
                return;
        }
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        switch (this.a) {
            case 0:
                return an.M(3.0f) + an.M(3.0f) + this.b;
            default:
                return this.b;
        }
    }

    public vk8(boolean z, int i, int i2) {
        this.a = (byte) 0;
        this.b = an.M(21.0f);
        this.c = z ? sk8.c(i, i2) : sk8.a(i, i2);
    }
}
