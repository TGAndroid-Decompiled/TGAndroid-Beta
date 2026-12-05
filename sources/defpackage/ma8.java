package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
public final class ma8 extends ReplacementSpan {
    public final byte a;
    public int b;
    public final Object c;

    public ma8(int i) {
        this.a = (byte) 1;
        Paint paint = new Paint(1);
        this.c = paint;
        this.b = i;
        paint.setColor(lvb.p1(0.3f, lvb.w0(null, lvb.ee, false)));
    }

    public final void a(int i) {
        ja8 ja8Var = (ja8) this.c;
        if (ja8Var != null) {
            ja8Var.a = i / 2.0f;
            ja8Var.d();
            this.b = i;
        }
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                ja8 ja8Var = (ja8) obj;
                if (ja8Var != null) {
                    int i6 = (i3 + i5) / 2;
                    int i7 = this.b;
                    ja8Var.setBounds((int) (pl.M(3.0f) + f), i6 - this.b, (int) (f + pl.M(5.0f) + i7), i6 + i7);
                    ja8Var.draw(canvas);
                    return;
                }
                return;
            default:
                float M = ((i3 + i5) / 2.0f) + pl.M(1.33f);
                RectF rectF = pl.P;
                float M2 = pl.M(6.66f) / 2.0f;
                rectF.set(f, M - M2, this.b + f, M + M2);
                Paint paint2 = (Paint) obj;
                paint2.setColor(lvb.p1(0.3f, lvb.w0(null, lvb.ee, false)));
                canvas.drawRoundRect(rectF, M2, M2, paint2);
                return;
        }
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        switch (this.a) {
            case 0:
                return pl.M(3.0f) + pl.M(3.0f) + this.b;
            default:
                return this.b;
        }
    }

    public ma8(boolean z, int i, int i2) {
        this.a = (byte) 0;
        this.b = pl.M(21.0f);
        this.c = z ? ja8.c(i, i2) : ja8.a(i, i2);
    }
}
