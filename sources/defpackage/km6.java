package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
public final class km6 extends ReplacementSpan {
    public final byte a;
    public final Object b;
    public final Paint c;
    public final t3c d;

    public km6(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new RectF();
                this.c = new Paint(1);
                this.d = new t3c(uo6.M0(2131748464, null), 9.0f, cn.o());
                return;
            default:
                this.b = new RectF();
                this.c = new Paint(1);
                this.d = new t3c(uo6.M0(2131748464, null), 8.0f, cn.o());
                return;
        }
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        t3c t3cVar = this.d;
        Object obj = this.b;
        Paint paint2 = this.c;
        switch (b) {
            case 0:
                float M = ((i3 + i5) / 2.0f) + cn.M(0.0f);
                RectF rectF = (RectF) obj;
                rectF.set(f, M - cn.M(6.0f), t3cVar.j() + f + cn.M(8.0f), cn.M(6.0f) + M);
                paint2.setColor(-572850);
                canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint2);
                this.d.c(cn.M(4.0f) + f, M, 1.0f, -1, canvas);
                return;
            case 1:
                float M2 = ((i3 + i5) / 2.0f) + cn.M(1.33f);
                RectF rectF2 = (RectF) obj;
                rectF2.set(f, M2 - cn.M(7.0f), t3cVar.j() + f + cn.M(12.0f), cn.M(7.0f) + M2);
                paint2.setColor(-572850);
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                this.d.c(cn.M(6.0f) + f, M2, 1.0f, -1, canvas);
                return;
            default:
                float M3 = ((i3 + i5) / 2.0f) + cn.M(1.0f);
                paint2.setColor(d7c.u0(d7c.xi, (z6c) obj));
                RectF rectF3 = cn.P;
                rectF3.set(f, M3 - cn.M(9.0f), cn.M(16.0f) + f + t3cVar.c, cn.M(9.0f) + M3);
                canvas.drawRoundRect(rectF3, cn.M(9.0f), cn.M(9.0f), paint2);
                this.d.c(f + cn.M(8.0f), M3, 1.0f, -1, canvas);
                return;
        }
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        switch (this.a) {
            case 0:
                return (int) (this.d.j() + cn.M(8.0f));
            case 1:
                return (int) (this.d.j() + cn.M(12.0f));
            default:
                return (int) (cn.M(16.0f) + this.d.c);
        }
    }

    public km6(z6c z6cVar) {
        this.a = (byte) 2;
        this.b = z6cVar;
        this.d = new t3c(uo6.M0(2131744690, null), 12.0f, cn.o());
        this.c = new Paint(1);
    }
}
