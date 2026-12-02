package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
public final class kc6 extends ReplacementSpan {
    public final byte a;
    public final Object b;
    public final Paint c;
    public final upb d;

    public kc6(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new RectF();
                this.c = new Paint(1);
                this.d = new upb(ue6.M0(2131748568, null), 9.0f, gl.o());
                return;
            default:
                this.b = new RectF();
                this.c = new Paint(1);
                this.d = new upb(ue6.M0(2131748568, null), 8.0f, gl.o());
                return;
        }
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        upb upbVar = this.d;
        Object obj = this.b;
        Paint paint2 = this.c;
        switch (b) {
            case 0:
                float M = ((i3 + i5) / 2.0f) + gl.M(0.0f);
                RectF rectF = (RectF) obj;
                rectF.set(f, M - gl.M(6.0f), upbVar.j() + f + gl.M(8.0f), gl.M(6.0f) + M);
                paint2.setColor(-572850);
                canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint2);
                this.d.c(gl.M(4.0f) + f, M, 1.0f, -1, canvas);
                return;
            case 1:
                float M2 = ((i3 + i5) / 2.0f) + gl.M(1.33f);
                RectF rectF2 = (RectF) obj;
                rectF2.set(f, M2 - gl.M(7.0f), upbVar.j() + f + gl.M(12.0f), gl.M(7.0f) + M2);
                paint2.setColor(-572850);
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                this.d.c(gl.M(6.0f) + f, M2, 1.0f, -1, canvas);
                return;
            default:
                float M3 = ((i3 + i5) / 2.0f) + gl.M(1.0f);
                paint2.setColor(etb.v0(etb.Fi, (atb) obj));
                RectF rectF3 = gl.P;
                rectF3.set(f, M3 - gl.M(9.0f), gl.M(16.0f) + f + upbVar.c, gl.M(9.0f) + M3);
                canvas.drawRoundRect(rectF3, gl.M(9.0f), gl.M(9.0f), paint2);
                this.d.c(f + gl.M(8.0f), M3, 1.0f, -1, canvas);
                return;
        }
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        switch (this.a) {
            case 0:
                return (int) (this.d.j() + gl.M(8.0f));
            case 1:
                return (int) (this.d.j() + gl.M(12.0f));
            default:
                return (int) (gl.M(16.0f) + this.d.c);
        }
    }

    public kc6(atb atbVar) {
        this.a = (byte) 2;
        this.b = atbVar;
        this.d = new upb(ue6.M0(2131744881, null), 12.0f, gl.o());
        this.c = new Paint(1);
    }
}
