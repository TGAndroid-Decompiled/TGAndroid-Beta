package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
public final class e98 extends ReplacementSpan {
    public final byte a;
    public int b;
    public final Object c;

    public e98(int i) {
        this.a = (byte) 1;
        Paint paint = new Paint(1);
        this.c = paint;
        this.b = i;
        paint.setColor(wtb.p1(0.3f, wtb.w0(null, wtb.ee, false)));
    }

    public final void a(int i) {
        b98 b98Var = (b98) this.c;
        if (b98Var != null) {
            b98Var.a = i / 2.0f;
            b98Var.d();
            this.b = i;
        }
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                b98 b98Var = (b98) obj;
                if (b98Var != null) {
                    int i6 = (i3 + i5) / 2;
                    int i7 = this.b;
                    b98Var.setBounds((int) (pl.M(3.0f) + f), i6 - this.b, (int) (f + pl.M(5.0f) + i7), i6 + i7);
                    b98Var.draw(canvas);
                    return;
                }
                return;
            default:
                float M = ((i3 + i5) / 2.0f) + pl.M(1.33f);
                RectF rectF = pl.P;
                float M2 = pl.M(6.66f) / 2.0f;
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
                return pl.M(3.0f) + pl.M(3.0f) + this.b;
            default:
                return this.b;
        }
    }

    public e98(boolean z, int i, int i2) {
        this.a = (byte) 0;
        this.b = pl.M(21.0f);
        this.c = z ? b98.c(i, i2) : b98.a(i, i2);
    }
}
