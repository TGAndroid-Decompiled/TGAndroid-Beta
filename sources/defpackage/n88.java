package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
public final class n88 extends ReplacementSpan {
    public final byte a;
    public int b;
    public final Object c;

    public n88(int i) {
        this.a = (byte) 1;
        Paint paint = new Paint(1);
        this.c = paint;
        this.b = i;
        paint.setColor(ctb.p1(0.3f, ctb.w0(null, ctb.ee, false)));
    }

    public final void a(int i) {
        k88 k88Var = (k88) this.c;
        if (k88Var != null) {
            k88Var.a = i / 2.0f;
            k88Var.d();
            this.b = i;
        }
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                k88 k88Var = (k88) obj;
                if (k88Var != null) {
                    int i6 = (i3 + i5) / 2;
                    int i7 = this.b;
                    k88Var.setBounds((int) (gl.M(3.0f) + f), i6 - this.b, (int) (f + gl.M(5.0f) + i7), i6 + i7);
                    k88Var.draw(canvas);
                    return;
                }
                return;
            default:
                float M = ((i3 + i5) / 2.0f) + gl.M(1.33f);
                RectF rectF = gl.P;
                float M2 = gl.M(6.66f) / 2.0f;
                rectF.set(f, M - M2, this.b + f, M + M2);
                Paint paint2 = (Paint) obj;
                paint2.setColor(ctb.p1(0.3f, ctb.w0(null, ctb.ee, false)));
                canvas.drawRoundRect(rectF, M2, M2, paint2);
                return;
        }
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        switch (this.a) {
            case 0:
                return gl.M(3.0f) + gl.M(3.0f) + this.b;
            default:
                return this.b;
        }
    }

    public n88(boolean z, int i, int i2) {
        this.a = (byte) 0;
        this.b = gl.M(21.0f);
        this.c = z ? k88.c(i, i2) : k88.a(i, i2);
    }
}
