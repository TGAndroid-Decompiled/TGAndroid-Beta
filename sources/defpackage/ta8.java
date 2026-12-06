package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
public final class ta8 extends ReplacementSpan {
    public final byte a;
    public int b;
    public final Object c;

    public ta8(int i) {
        this.a = (byte) 1;
        Paint paint = new Paint(1);
        this.c = paint;
        this.b = i;
        paint.setColor(svb.r1(0.3f, svb.x0(null, svb.ee, false)));
    }

    public final void a(int i) {
        qa8 qa8Var = (qa8) this.c;
        if (qa8Var != null) {
            qa8Var.a = i / 2.0f;
            qa8Var.d();
            this.b = i;
        }
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                qa8 qa8Var = (qa8) obj;
                if (qa8Var != null) {
                    int i6 = (i3 + i5) / 2;
                    int i7 = this.b;
                    qa8Var.setBounds((int) (ul.M(3.0f) + f), i6 - this.b, (int) (f + ul.M(5.0f) + i7), i6 + i7);
                    qa8Var.draw(canvas);
                    return;
                }
                return;
            default:
                float M = ((i3 + i5) / 2.0f) + ul.M(1.33f);
                RectF rectF = ul.P;
                float M2 = ul.M(6.66f) / 2.0f;
                rectF.set(f, M - M2, this.b + f, M + M2);
                Paint paint2 = (Paint) obj;
                paint2.setColor(svb.r1(0.3f, svb.x0(null, svb.ee, false)));
                canvas.drawRoundRect(rectF, M2, M2, paint2);
                return;
        }
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        switch (this.a) {
            case 0:
                return ul.M(3.0f) + ul.M(3.0f) + this.b;
            default:
                return this.b;
        }
    }

    public ta8(boolean z, int i, int i2) {
        this.a = (byte) 0;
        this.b = ul.M(21.0f);
        this.c = z ? qa8.c(i, i2) : qa8.a(i, i2);
    }
}
