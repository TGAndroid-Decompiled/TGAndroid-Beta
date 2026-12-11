package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
public final class pb8 extends ReplacementSpan {
    public final byte a;
    public int b;
    public final Object c;

    public pb8(int i) {
        this.a = (byte) 1;
        Paint paint = new Paint(1);
        this.c = paint;
        this.b = i;
        paint.setColor(jwb.r1(0.3f, jwb.x0(null, jwb.ee, false)));
    }

    public final void a(int i) {
        mb8 mb8Var = (mb8) this.c;
        if (mb8Var != null) {
            mb8Var.a = i / 2.0f;
            mb8Var.d();
            this.b = i;
        }
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                mb8 mb8Var = (mb8) obj;
                if (mb8Var != null) {
                    int i6 = (i3 + i5) / 2;
                    int i7 = this.b;
                    mb8Var.setBounds((int) (am.M(3.0f) + f), i6 - this.b, (int) (f + am.M(5.0f) + i7), i6 + i7);
                    mb8Var.draw(canvas);
                    return;
                }
                return;
            default:
                float M = ((i3 + i5) / 2.0f) + am.M(1.33f);
                RectF rectF = am.P;
                float M2 = am.M(6.66f) / 2.0f;
                rectF.set(f, M - M2, this.b + f, M + M2);
                Paint paint2 = (Paint) obj;
                paint2.setColor(jwb.r1(0.3f, jwb.x0(null, jwb.ee, false)));
                canvas.drawRoundRect(rectF, M2, M2, paint2);
                return;
        }
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        switch (this.a) {
            case 0:
                return am.M(3.0f) + am.M(3.0f) + this.b;
            default:
                return this.b;
        }
    }

    public pb8(boolean z, int i, int i2) {
        this.a = (byte) 0;
        this.b = am.M(21.0f);
        this.c = z ? mb8.c(i, i2) : mb8.a(i, i2);
    }
}
