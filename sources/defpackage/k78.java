package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
public final class k78 extends ReplacementSpan {
    public final byte a;
    public int b;
    public final Object c;

    public k78(int i) {
        this.a = (byte) 1;
        Paint paint = new Paint(1);
        this.c = paint;
        this.b = i;
        paint.setColor(xrb.p1(0.3f, xrb.w0(null, xrb.ee, false)));
    }

    public final void a(int i) {
        h78 h78Var = (h78) this.c;
        if (h78Var != null) {
            h78Var.a = i / 2.0f;
            h78Var.d();
            this.b = i;
        }
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                h78 h78Var = (h78) obj;
                if (h78Var != null) {
                    int i6 = (i3 + i5) / 2;
                    int i7 = this.b;
                    h78Var.setBounds((int) (hl.M(3.0f) + f), i6 - this.b, (int) (f + hl.M(5.0f) + i7), i6 + i7);
                    h78Var.draw(canvas);
                    return;
                }
                return;
            default:
                float M = ((i3 + i5) / 2.0f) + hl.M(1.33f);
                RectF rectF = hl.P;
                float M2 = hl.M(6.66f) / 2.0f;
                rectF.set(f, M - M2, this.b + f, M + M2);
                Paint paint2 = (Paint) obj;
                paint2.setColor(xrb.p1(0.3f, xrb.w0(null, xrb.ee, false)));
                canvas.drawRoundRect(rectF, M2, M2, paint2);
                return;
        }
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        switch (this.a) {
            case 0:
                return hl.M(3.0f) + hl.M(3.0f) + this.b;
            default:
                return this.b;
        }
    }

    public k78(boolean z, int i, int i2) {
        this.a = (byte) 0;
        this.b = hl.M(21.0f);
        this.c = z ? h78.c(i, i2) : h78.a(i, i2);
    }
}
