package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
import org.telegram.messenger.Utilities;
public final class t0 extends ReplacementSpan {
    public static final int d = 0;
    public final byte a = 0;
    public final Paint b = new Paint(1);
    public final nqb c;

    public t0() {
        nqb nqbVar = new nqb("x50", 13.0f, ol.o1("fonts/num.otf"));
        this.c = nqbVar;
        nqbVar.a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        Paint paint2 = this.b;
        nqb nqbVar = this.c;
        switch (b) {
            case 0:
                float f2 = (i3 + i5) / 2.0f;
                RectF rectF = ol.P;
                rectF.set(f, f2 - ol.M(7.66f), nqbVar.c + f + ol.M(6.66f), ol.M(7.66f) + f2);
                canvas.saveLayerAlpha(rectF, 255, 31);
                paint2.setColor(paint.getColor());
                canvas.drawRoundRect(rectF, ol.M(5.0f), ol.M(5.0f), paint2);
                this.c.c(f + ol.M(3.33f), f2, 1.0f, -1, canvas);
                canvas.restore();
                return;
            default:
                float O = ol.O(14.66f);
                float f3 = (i3 + i5) / 2.0f;
                RectF rectF2 = ol.P;
                float f4 = O / 2.0f;
                rectF2.set(f, f3 - f4, ((int) (nqbVar.c + ol.M(10.0f))) + f, f4 + f3);
                int i6 = xtb.z6;
                paint2.setColor(xtb.p1(0.15f, xtb.w0(null, i6, false)));
                canvas.drawRoundRect(rectF2, ol.M(4.0f), ol.M(4.0f), paint2);
                int w0 = xtb.w0(null, i6, false);
                float i7 = Utilities.i((paint.getAlpha() << 1) / 255.0f, 1.0f, 0.0f);
                this.c.c(f + ol.M(5.0f), f3, i7, w0, canvas);
                return;
        }
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        float f;
        int M;
        switch (this.a) {
            case 0:
                f = this.c.c;
                M = ol.M(6.66f);
                break;
            default:
                f = this.c.c;
                M = ol.M(10.0f);
                break;
        }
        return (int) (f + M);
    }

    public t0(int i) {
        this.c = new nqb(pf6.G(i, "BusinessRepliesMore", new Object[0]), 9.33f, ol.o());
    }
}
