package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class h97 extends bn {
    public final j97 a;

    public h97(j97 j97Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = j97Var;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        j97 j97Var = this.a;
        int i6 = j97Var.E;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        j97Var.c.set((int) f, js8.g(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
