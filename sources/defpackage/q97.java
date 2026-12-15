package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class q97 extends bn {
    public final s97 a;

    public q97(s97 s97Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = s97Var;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        s97 s97Var = this.a;
        int i6 = s97Var.E;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        s97Var.c.set((int) f, zs8.g(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
