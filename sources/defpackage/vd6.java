package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
public final class vd6 extends ReplacementSpan {
    public final byte a;
    public final Object b;
    public final Paint c;
    public final hsb d;

    public vd6(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new RectF();
                this.c = new Paint(1);
                this.d = new hsb(fg6.M0(2131748569, null), 9.0f, ul.o());
                return;
            default:
                this.b = new RectF();
                this.c = new Paint(1);
                this.d = new hsb(fg6.M0(2131748569, null), 8.0f, ul.o());
                return;
        }
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        hsb hsbVar = this.d;
        Object obj = this.b;
        Paint paint2 = this.c;
        switch (b) {
            case 0:
                float M = ((i3 + i5) / 2.0f) + ul.M(0.0f);
                RectF rectF = (RectF) obj;
                rectF.set(f, M - ul.M(6.0f), hsbVar.j() + f + ul.M(8.0f), ul.M(6.0f) + M);
                paint2.setColor(-572850);
                canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint2);
                this.d.c(ul.M(4.0f) + f, M, 1.0f, -1, canvas);
                return;
            case 1:
                float M2 = ((i3 + i5) / 2.0f) + ul.M(1.33f);
                RectF rectF2 = (RectF) obj;
                rectF2.set(f, M2 - ul.M(7.0f), hsbVar.j() + f + ul.M(12.0f), ul.M(7.0f) + M2);
                paint2.setColor(-572850);
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                this.d.c(ul.M(6.0f) + f, M2, 1.0f, -1, canvas);
                return;
            default:
                float M3 = ((i3 + i5) / 2.0f) + ul.M(1.0f);
                paint2.setColor(svb.w0(svb.Di, (nvb) obj));
                RectF rectF3 = ul.P;
                rectF3.set(f, M3 - ul.M(9.0f), ul.M(16.0f) + f + hsbVar.c, ul.M(9.0f) + M3);
                canvas.drawRoundRect(rectF3, ul.M(9.0f), ul.M(9.0f), paint2);
                this.d.c(f + ul.M(8.0f), M3, 1.0f, -1, canvas);
                return;
        }
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        switch (this.a) {
            case 0:
                return (int) (this.d.j() + ul.M(8.0f));
            case 1:
                return (int) (this.d.j() + ul.M(12.0f));
            default:
                return (int) (ul.M(16.0f) + this.d.c);
        }
    }

    public vd6(nvb nvbVar) {
        this.a = (byte) 2;
        this.b = nvbVar;
        this.d = new hsb(fg6.M0(2131744836, null), 12.0f, ul.o());
        this.c = new Paint(1);
    }
}
