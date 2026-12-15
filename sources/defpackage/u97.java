package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class u97 extends bn {
    public final w97 a;

    public u97(w97 w97Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = w97Var;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        w97 w97Var = this.a;
        int i6 = w97Var.E;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        w97Var.c.set((int) f, dt8.g(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
