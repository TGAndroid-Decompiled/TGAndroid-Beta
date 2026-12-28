package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
public final class qc8 extends ReplacementSpan {
    public final byte a;
    public int b;
    public final Object c;

    public qc8(int i) {
        this.a = (byte) 1;
        Paint paint = new Paint(1);
        this.c = paint;
        this.b = i;
        paint.setColor(aje.q1(0.3f, aje.v0(null, aje.Yd, false)));
    }

    public final void a(int i) {
        nc8 nc8Var = (nc8) this.c;
        if (nc8Var != null) {
            nc8Var.a = i / 2.0f;
            nc8Var.d();
            this.b = i;
        }
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                nc8 nc8Var = (nc8) obj;
                if (nc8Var != null) {
                    int i6 = (i3 + i5) / 2;
                    int i7 = this.b;
                    nc8Var.setBounds((int) (nm.M(3.0f) + f), i6 - this.b, (int) (f + nm.M(5.0f) + i7), i6 + i7);
                    nc8Var.draw(canvas);
                    return;
                }
                return;
            default:
                float M = ((i3 + i5) / 2.0f) + nm.M(1.33f);
                RectF rectF = nm.P;
                float M2 = nm.M(6.66f) / 2.0f;
                rectF.set(f, M - M2, this.b + f, M + M2);
                Paint paint2 = (Paint) obj;
                paint2.setColor(aje.q1(0.3f, aje.v0(null, aje.Yd, false)));
                canvas.drawRoundRect(rectF, M2, M2, paint2);
                return;
        }
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        switch (this.a) {
            case 0:
                return nm.M(3.0f) + nm.M(3.0f) + this.b;
            default:
                return this.b;
        }
    }

    public qc8(boolean z, int i, int i2) {
        this.a = (byte) 0;
        this.b = nm.M(21.0f);
        this.c = z ? nc8.c(i, i2) : nc8.a(i, i2);
    }
}
